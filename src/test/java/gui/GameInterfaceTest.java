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
import javafx.scene.control.Slider;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ContentDisplay;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import logic.DifficultyMode;
import logic.GameLogic;
import logic.ShovelMode;
import logic.SoundLogic;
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
        System.setProperty(SoundLogic.DISABLE_AUDIO_PROPERTY, "true");
        try { Platform.startup(() -> Platform.setImplicitExit(false)); }
        catch (IllegalStateException alreadyStarted) { /* Shared with existing tests. */ }
    }

    private static void onFx(Runnable action) throws Exception {
        FutureTask<Void> task = new FutureTask<>(action, null);
        Platform.runLater(task);
        task.get(30, TimeUnit.SECONDS);
    }

    private static GamePane freshGame() {
        return freshGame(DifficultyMode.NORMAL);
    }

    private static GamePane freshGame(DifficultyMode difficultyMode) {
        GameLogic logic = GameLogic.getInstance();
        logic.setDifficultyMode(difficultyMode);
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

    @Test void shopUsesCompactHoverTilesWithoutDesktopScrolling() throws Exception {
        onFx(() -> {
            GamePane root = freshGame();
            scene(root, 1440, 900);
            TilePane grid = (TilePane) root.lookup("#shop-items-grid");
            assertEquals(2, grid.getPrefColumns());
            assertEquals(13, grid.getChildren().size());

            var card = ShopPane.getInstance().getItemCard("Reset Board");
            Button button = (Button) card.lookup(".shop-item-button");
            assertEquals(ContentDisplay.GRAPHIC_ONLY, button.getContentDisplay());
            assertInstanceOf(VBox.class, button.getGraphic());
            VBox face = (VBox) button.getGraphic();
            assertInstanceOf(ImageView.class, face.getChildren().getFirst());
            assertEquals("Reset Board", ((Label) face.getChildren().get(1)).getText());
            assertEquals("10 coins", ((Label) face.getChildren().getLast()).getText());
            assertTrue(button.getTooltip().getText().contains("Replace the board"));
            assertTrue(button.getTooltip().getText().contains("Buy · 10 coins"));
            assertTrue(button.getTooltip().getText().contains("multiplied by 2.0"));

            ScrollPane items = (ScrollPane) root.lookup("#shop-items-scroll");
            boolean verticalBarVisible = items.lookupAll(".scroll-bar").stream()
                    .filter(ScrollBar.class::isInstance)
                    .map(ScrollBar.class::cast)
                    .anyMatch(bar -> bar.getOrientation() == javafx.geometry.Orientation.VERTICAL && bar.isVisible());
            assertFalse(verticalBarVisible, "The normal desktop shop should show all item tiles without scrolling");
        });
    }

    @Test void shopPricesAndAudioSlidersUpdateImmediately() throws Exception {
        onFx(() -> {
            GamePane root = freshGame();
            scene(root, 1440, 900);

            var revealCard = ShopPane.getInstance().getItemCard("Reveal Tile");
            Button reveal = (Button) revealCard.lookup(".shop-item-button");
            VBox face = (VBox) reveal.getGraphic();
            Label visiblePrice = (Label) face.getChildren().getLast();
            assertEquals("FREE", visiblePrice.getText());
            reveal.fire();
            assertEquals("5 coins", visiblePrice.getText());
            assertTrue(reveal.getTooltip().getText().contains("Buy · 5 coins"));

            SoundLogic sound = SoundLogic.getInstance();
            double originalMusic = sound.getMusicVolume();
            double originalEffects = sound.getSfxVolume();
            Slider music = (Slider) root.lookup("#music-volume-slider");
            Slider effects = (Slider) root.lookup("#effects-volume-slider");
            assertNotNull(music);
            assertNotNull(effects);
            music.setValue(25);
            effects.setValue(0);
            assertEquals(0.25, sound.getMusicVolume(), 0.001);
            assertEquals(0, sound.getSfxVolume(), 0.001);
            assertTrue(sound.isMuteSfx());
            effects.setValue(70);
            assertEquals(0.70, sound.getSfxVolume(), 0.001);
            assertFalse(sound.isMuteSfx());
            music.setValue(originalMusic * 100);
            effects.setValue(originalEffects * 100);
        });
    }

    @Test void digEffectsPreserveScoringAndClearOnCompletionAndReset() throws Exception {
        var boardRef = new java.util.concurrent.atomic.AtomicReference<FruitSquarePane>();
        onFx(() -> {
            GamePane root = freshGame();
            scene(root, 1440, 900);
            GameLogic logic = GameLogic.getInstance();
            FruitSquarePane board = logic.getUiPane();
            boardRef.set(board);
            logic.setGrid(new model.Plum(0, 0), 0, 0);
            logic.setSquareMarks(SquareMark.PLUM, 0, 0);
            logic.setSquareStates(SquareState.CONCEALED, 0, 0);
            int before = logic.getPoints();
            var tile = board.getSquare(0, 0);
            tile.onClickTest();
            int gained = logic.getPoints() - before;
            assertTrue(gained > 0);
            assertEquals(14, logic.getTurns());
            var effect = tile.lookup(".dig-animation");
            assertNotNull(effect);
            assertTrue(effect.isMouseTransparent());
            assertFalse(effect.isManaged());
            assertEquals("+" + gained, ((javafx.scene.text.Text) effect.lookup(".dig-score")).getText());
            tile.onClickTest();
            assertEquals(14, logic.getTurns(), "Repeated clicks must not dig a secured tile twice");
            assertEquals(before + gained, logic.getPoints());
        });
        // Wait off the FX thread so real animation pulses can finish.
        Thread.sleep(1300);
        onFx(() -> {
            assertNull(boardRef.get().getSquare(0, 0).lookup(".dig-animation"));
            GameLogic logic = GameLogic.getInstance();
            logic.setGrid(new model.Plum(1, 1), 1, 1);
            logic.setSquareMarks(SquareMark.PLUM, 1, 1);
            logic.setSquareStates(SquareState.CONCEALED, 1, 1);
            boardRef.get().getSquare(1, 1).onClickTest();
            assertNotNull(boardRef.get().getSquare(1, 1).lookup(".dig-animation"));
            logic.newGame();
            assertTrue(boardRef.get().lookupAll(".dig-animation").isEmpty(), "Reset must remove active effects");
        });
    }

    @Test void titleScreenLetsPlayersChooseAndChangeDifficulty() throws Exception {
        onFx(() -> {
            Stage stage = new Stage();
            try {
                stage.setScene(new TitleScreen(stage).getScene());
                ((Button) stage.getScene().lookup("#start-game-button")).fire();
                assertNotNull(stage.getScene().lookup("#mode-easy"));
                ((Button) stage.getScene().lookup("#mode-easy")).fire();
                assertEquals(DifficultyMode.EASY, GameLogic.getInstance().getDifficultyMode());
                assertInstanceOf(GamePane.class, stage.getScene().getRoot());

                stage.setScene(new TitleScreen(stage).getScene());
                ((Button) stage.getScene().lookup("#start-game-button")).fire();
                ((Button) stage.getScene().lookup("#mode-normal")).fire();
                assertEquals(DifficultyMode.NORMAL, GameLogic.getInstance().getDifficultyMode());
                assertInstanceOf(GamePane.class, stage.getScene().getRoot());

                stage.setScene(new TitleScreen(stage).getScene());
                ((Button) stage.getScene().lookup("#start-game-button")).fire();
                assertNotNull(stage.getScene().lookup("#mode-hard"));
                ((Button) stage.getScene().lookup("#mode-hard")).fire();
                assertEquals(DifficultyMode.HARD, GameLogic.getInstance().getDifficultyMode());
                assertEquals(12, GameLogic.getInstance().getTurns());
                assertInstanceOf(GamePane.class, stage.getScene().getRoot());
            } finally {
                stage.close();
            }
        });
    }

    @Test void hardModeChargesForTheFirstRevealAndResetsItsPrice() throws Exception {
        onFx(() -> {
            GamePane root = freshGame(DifficultyMode.HARD);
            scene(root, 1440, 900);
            GameLogic logic = GameLogic.getInstance();
            Button reveal = (Button) ShopPane.getInstance().getItemCard("Reveal Tile")
                    .lookup(".shop-item-button");
            assertEquals(12, logic.getTurns());
            assertTrue(reveal.getText().contains("5 coins"));

            new model.Plum().pointAfterMulti(100);
            assertEquals("Coins: 0", ((Label) root.lookup("#coin-value")).getText());
            assertEquals("100/125 points toward next coin",
                    ((Label) root.lookup("#coin-progress")).getText());

            reveal.fire();
            assertFalse(logic.isUsingSpecial());
            assertTrue(newestMessage(root).contains("need 5, have 0"));

            logic.setCoins(5);
            reveal.fire();
            assertTrue(logic.isUsingSpecial());
            assertEquals(0, logic.getCoins());
            assertTrue(reveal.getText().contains("10 coins"));

            logic.newGame();
            ControlPane.getInstance().reset();
            assertEquals(DifficultyMode.HARD, logic.getDifficultyMode());
            assertEquals(12, logic.getTurns());
            assertTrue(((Button) ShopPane.getInstance().getItemCard("Reveal Tile")
                    .lookup(".shop-item-button")).getText().contains("5 coins"));
        });
    }

    @Test void easyModeKeepsLinearAndMultiplicativeShopPricesFixed() throws Exception {
        onFx(() -> {
            GamePane root = freshGame(DifficultyMode.EASY);
            scene(root, 1440, 900);
            GameLogic logic = GameLogic.getInstance();
            logic.setCoins(50);

            var protectionCard = ShopPane.getInstance().getItemCard("Beer Protection");
            Button protection = (Button) protectionCard.lookup(".shop-item-button");
            protection.fire();
            assertEquals(47, logic.getCoins());
            assertTrue(protection.getTooltip().getText().contains("Prices stay fixed in Easy mode"));
            logic.setBeerProtection(false);
            protection.fire();
            assertEquals(44, logic.getCoins());
            assertTrue(protection.getText().contains("3 coins"));

            Button reset = (Button) ShopPane.getInstance().getItemCard("Reset Board")
                    .lookup(".shop-item-button");
            reset.fire();
            reset.fire();
            assertEquals(24, logic.getCoins());
            assertTrue(reset.getText().contains("10 coins"));

            Button reveal = (Button) ShopPane.getInstance().getItemCard("Reveal Tile")
                    .lookup(".shop-item-button");
            reveal.fire();
            logic.getUiPane().getSquare(0, 0).onClickTest();
            reveal.fire();
            assertTrue(reveal.getText().contains("Use free"));

            logic.newGame();
            ControlPane.getInstance().reset();
            assertEquals(DifficultyMode.EASY, logic.getDifficultyMode());
            assertTrue(((Button) ShopPane.getInstance().getItemCard("Reset Board")
                    .lookup(".shop-item-button")).getText().contains("10 coins"));
        });
    }

    @Test void normalModeRetainsShopInflation() throws Exception {
        onFx(() -> {
            GamePane root = freshGame();
            scene(root, 1440, 900);
            GameLogic logic = GameLogic.getInstance();
            logic.setCoins(50);

            Button protection = (Button) ShopPane.getInstance().getItemCard("Beer Protection")
                    .lookup(".shop-item-button");
            protection.fire();
            assertTrue(protection.getText().contains("4 coins"));
            logic.setBeerProtection(false);
            protection.fire();
            assertEquals(43, logic.getCoins());
            assertTrue(protection.getText().contains("5 coins"));

            Button reset = (Button) ShopPane.getInstance().getItemCard("Reset Board")
                    .lookup(".shop-item-button");
            reset.fire();
            assertTrue(reset.getText().contains("20 coins"));
        });
    }
}
