package gui;

import gui.controlPane.ControlPane;
import gui.controlPane.shop.ShopPane;
import gui.mainGamePane.FruitSquarePane;
import javafx.application.Platform;
import javafx.css.PseudoClass;
import javafx.embed.swing.SwingFXUtils;
import javafx.geometry.Bounds;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import logic.GameLogic;
import logic.ShovelMode;
import logic.SquareState;
import logic.SquareMark;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;

/** UI integration checks use the real shop, board and controls on the FX thread. */
public class GameInterfaceTest {
    @BeforeAll static void startToolkit() {
        try { Platform.startup(() -> Platform.setImplicitExit(false)); }
        catch (IllegalStateException alreadyStarted) { /* Shared with existing tests. */ }
    }

    private static void onFx(Runnable action) throws Exception {
        FutureTask<Void> task = new FutureTask<>(action, null);
        Platform.runLater(task);
        task.get(30, TimeUnit.SECONDS);
    }

    private static GamePane freshGame() {
        GameLogic logic = GameLogic.getInstance();
        FruitSquarePane board = new FruitSquarePane();
        logic.setUiPane(board);
        logic.newGame();
        logic.setShovelMode(ShovelMode.MINES);
        ControlPane controls = ControlPane.getInstance();
        controls.reset();
        return new GamePane(board, ShopPane.getInstance(), controls);
    }

    private static Scene scene(GamePane root, int width, int height) {
        Scene scene = new Scene(root, width, height);
        scene.getStylesheets().add(GameInterfaceTest.class.getResource("/game.css").toExternalForm());
        root.resize(width, height);
        root.applyCss();
        root.layout();
        return scene;
    }

    private static Button buy(GamePane root, String itemId) {
        String name = switch (itemId) {
            case "bomb-protection" -> "Bomb Protection";
            case "delete-debuff" -> "Delete Debuff";
            case "reveal-tile" -> "Reveal Tile";
            case "reveal-destroyed" -> "Reveal Destroyed";
            case "recover-destroyed" -> "Recover Destroyed";
            case "fruit-upgrader" -> "Fruit Upgrader";
            default -> throw new IllegalArgumentException("Unknown shop item: " + itemId);
        };
        var card = ShopPane.getInstance().getItemCard(name);
        assertNotNull(card, "Shop card should exist for " + itemId);
        return (Button) card.lookup(".button");
    }

    private static String newestMessage(GamePane root) {
        return ((Label) ((VBox) root.lookup("#game-log")).getChildren().getFirst()).getText();
    }

    @Test void purchaseFeedbackAndTargetLifecycle() throws Exception {
        onFx(() -> {
            GamePane root = freshGame();
            scene(root, 1440, 900);
            GameLogic logic = GameLogic.getInstance();
            Button anchor = (Button) root.lookup("#tool-anchor");
            anchor.fire();
            assertTrue(anchor.getPseudoClassStates().contains(PseudoClass.getPseudoClass("selected")));
            assertEquals("Selected: Anchor", ((Label) root.lookup("#active-tool")).getText());
            buy(root, "bomb-protection").fire();
            assertTrue(newestMessage(root).contains("need 3, have 0"));
            Button reveal = buy(root, "reveal-tile");
            reveal.fire();
            assertTrue(logic.isUsingSpecial());
            assertTrue(reveal.getText().contains("5 coins"));
            assertTrue(((Label) root.lookup("#tool-instruction")).getText().contains("concealed tile"));
            assertFalse(anchor.getPseudoClassStates().contains(PseudoClass.getPseudoClass("selected")));
            buy(root, "bomb-protection").fire();
            assertTrue(newestMessage(root).contains("active special ability"));
            logic.setSquareStates(SquareState.DESTROYED, 0, 0);
            logic.getUiPane().getSquare(0, 0).onClickTest();
            assertTrue(newestMessage(root).contains("concealed tile"));
            assertTrue(logic.isUsingSpecial());
            logic.getUiPane().getSquare(1, 1).onClickTest();
            assertFalse(logic.isUsingSpecial());
            assertTrue(anchor.getPseudoClassStates().contains(PseudoClass.getPseudoClass("selected")));
            assertEquals(15, logic.getTurns(), "Preview must preserve turns");
            logic.setCoins(20);
            buy(root, "delete-debuff").fire();
            assertTrue(newestMessage(root).contains("no active 0.5x debuff"));
            assertEquals(20, logic.getCoins());
            ControlPane.getInstance().reset();
            assertEquals("Use free", buy(root, "reveal-tile").getText());
        });
    }

    @Test void visibleLogRetainsFourWrappingMessages() throws Exception {
        onFx(() -> {
            GamePane root = freshGame();
            scene(root, 1280, 720);
            for (int i = 1; i <= 6; i++) ControlPane.getInstance().addLogMessage("Message " + i);
            VBox log = (VBox) root.lookup("#game-log");
            assertEquals(4, log.getChildren().size());
            assertEquals("Message 6", newestMessage(root));
            assertEquals("Message 3", ((Label) log.getChildren().getLast()).getText());
            assertNotNull(log.getScene());
            log.getChildren().forEach(node -> assertTrue(((Label) node).isWrapText()));
        });
    }

    @Test void everySpecialAbilityShowsItsTargetAndReturnsToNormalTool() throws Exception {
        onFx(() -> {
            for (String item : new String[]{"reveal-tile", "reveal-destroyed", "recover-destroyed", "fruit-upgrader"}) {
                GamePane root = freshGame();
                scene(root, 800, 600);
                GameLogic logic = GameLogic.getInstance();
                logic.setCoins(100);
                logic.setGrid(new model.Plum(0, 0), 0, 0);
                logic.setSquareMarks(SquareMark.PLUM, 0, 0);
                logic.setSquareStates(item.contains("destroyed") ? SquareState.DESTROYED : SquareState.CONCEALED, 0, 0);
                buy(root, item).fire();
                assertTrue(logic.isUsingSpecial());
                String instruction = ((Label) root.lookup("#tool-instruction")).getText();
                assertTrue(instruction.contains(item.contains("destroyed") ? "destroyed tile" :
                        item.equals("fruit-upgrader") ? "fruit tile" : "concealed tile"));
                assertTrue(((Label) root.lookup("#compact-tool-instruction")).getText().contains(instruction));
                logic.getUiPane().getSquare(0, 0).onClickTest();
                assertFalse(logic.isUsingSpecial());
                assertEquals("Selected: Mines", ((Label) root.lookup("#active-tool")).getText());
                assertEquals(15, logic.getTurns());
            }
        });
    }

    @Test void boardAndPanelsFitAcrossWindowSizes() throws Exception {
        onFx(() -> {
            GamePane root = freshGame();
            Scene scene = scene(root, 1440, 900);
            for (int[] size : new int[][]{{1440, 900}, {1280, 720}, {800, 600}, {640, 480}, {1440, 900}}) {
                root.resize(size[0], size[1]);
                root.applyCss();
                root.layout();
                var viewport = root.lookup("#board-viewport");
                Bounds area = viewport.localToScene(viewport.getLayoutBounds());
                assertTrue(area.getMaxY() <= size[1] + 1, "The full board must fit vertically");
                for (var tile : GameLogic.getInstance().getUiPane().getAllCells()) {
                    Bounds bounds = tile.localToScene(tile.getLayoutBounds());
                    assertEquals(bounds.getWidth(), bounds.getHeight(), 0.1);
                    assertTrue(bounds.getMinX() >= area.getMinX() - 1, "Tile " + bounds + " outside " + area);
                    assertTrue(bounds.getMaxX() <= area.getMaxX() + 1);
                    assertTrue(bounds.getMinY() >= area.getMinY() - 1);
                    assertTrue(bounds.getMaxY() <= area.getMaxY() + 1);
                }
                for (String id : new String[]{"shop-panel", "control-panel"}) {
                    var panel = root.lookup("#" + id);
                    assertNotNull(panel);
                    assertTrue(panel.getLayoutBounds().getWidth() >= 220, id + " must remain readable");
                    Bounds bounds = panel.localToScene(panel.getLayoutBounds());
                    assertTrue(bounds.getMinX() >= 0);
                    assertTrue(bounds.getMaxX() <= size[0] + 1);
                }
                try {
                    Path directory = Path.of("build/reports/ui");
                    Files.createDirectories(directory);
                    ImageIO.write(SwingFXUtils.fromFXImage(root.snapshot(null, null), null), "png",
                            directory.resolve("game-" + size[0] + "x" + size[1] + ".png").toFile());
                } catch (Exception e) { throw new AssertionError(e); }
            }
        });
    }

    @Test void compactPanelsRemainReachableByScrolling() throws Exception {
        var reference = new java.util.concurrent.atomic.AtomicReference<GamePane>();
        onFx(() -> {
            GamePane root = freshGame();
            scene(root, 640, 480);
            reference.set(root);
            ((ScrollPane) root.lookup("#compact-scroll")).setVvalue(1);
        });
        onFx(() -> {
            GamePane root = reference.get();
            root.applyCss();
            root.layout();
            var controls = root.lookup("#control-panel");
            Bounds bounds = controls.localToScene(controls.getLayoutBounds());
            assertTrue(bounds.getMinY() < 200, "Scrolling must bring the controls into view: " + bounds);
            try {
                ImageIO.write(SwingFXUtils.fromFXImage(root.snapshot(null, null), null), "png",
                        Path.of("build/reports/ui/game-640x480-panels.png").toFile());
            } catch (Exception e) { throw new AssertionError(e); }
        });
    }

    @Test void shopBalanceRemainsVisibleWhileItemCardsScroll() throws Exception {
        onFx(() -> {
            GamePane root = freshGame();
            scene(root, 1440, 720);
            ScrollPane items = (ScrollPane) root.lookup("#shop-items-scroll");
            Label balance = (Label) root.lookup("#coin-value");
            double topBeforeScroll = balance.localToScene(balance.getLayoutBounds()).getMinY();
            items.setVvalue(1);
            root.layout();
            double topAfterScroll = balance.localToScene(balance.getLayoutBounds()).getMinY();
            assertEquals(topBeforeScroll, topAfterScroll, 0.1);
            assertTrue(((Label) root.lookup("#shop-header").lookup("#coin-value")).getText().startsWith("Coins: "));
        });
    }
}
