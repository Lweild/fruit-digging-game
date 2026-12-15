package gui;

import gui.controlPane.ControlPane;
import gui.controlPane.shop.ShopPane;
import gui.mainGamePane.FruitSquarePane;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import logic.DifficultyMode;
import logic.GameLogic;

/** Responsive gameplay layout. Compact windows stack the board above the panels. */
public class GamePane extends BorderPane {
    private final BoardViewport board;
    private final ShopPane shop;
    private final ScrollPane controls;
    private final HBox wide = new HBox(12);
    private final VBox compact = new VBox(12);
    private final ScrollPane compactScroll = new ScrollPane();
    private final HBox compactPanels = new HBox(12);
    private final VBox compactStatus = new VBox(3);
    private boolean compactMode;

    public GamePane(FruitSquarePane squares, ShopPane shopPane, ControlPane controlPane) {
        getStyleClass().add("game-root");
        setPadding(new Insets(14));
        Label title = new Label("FRUIT DIGGING  /  Explore · Collect · Upgrade");
        title.getStyleClass().add("game-title");
        Label toolHint = new Label();
        toolHint.textProperty().bind(javafx.beans.binding.Bindings.concat(
                controlPane.activeToolProperty(), ". ", controlPane.instructionProperty()));
        toolHint.setWrapText(true);
        toolHint.setId("compact-tool-instruction");
        Label feedback = new Label();
        feedback.textProperty().bind(controlPane.latestMessageProperty());
        feedback.setWrapText(true);
        feedback.setId("compact-feedback");
        compactStatus.getChildren().addAll(toolHint, feedback);
        compactStatus.getStyleClass().add("tool-status");
        DifficultyMode mode = GameLogic.getInstance().getDifficultyMode();
        String shopRule = switch (mode) {
            case NORMAL -> "Some shop prices rise.";
            case EASY -> "Fixed shop prices.";
            case HARD -> "12 turns · 125 points per coin · Reveal Tile starts at 5 coins · some shop prices rise.";
        };
        Label subtitle = new Label(mode.getDisplayName() + " mode · " + shopRule);
        subtitle.getStyleClass().add("game-subtitle");
        subtitle.setWrapText(true);
        VBox header = new VBox(4, title, subtitle, compactStatus);
        header.getStyleClass().add("game-header");
        setTop(header);
        BorderPane.setMargin(header, new Insets(0, 0, 12, 0));
        board = new BoardViewport(squares);
        board.setId("board-viewport");
        shop = shopPane;
        shop.setPrefWidth(250);
        controls = panelScroll(controlPane, 300);
        compactScroll.setFitToWidth(true);
        compactScroll.setId("compact-scroll");
        compactScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        compactScroll.setContent(compact);
        HBox.setHgrow(board, Priority.ALWAYS);
        HBox.setHgrow(shop, Priority.ALWAYS);
        HBox.setHgrow(controls, Priority.ALWAYS);
        compactPanels.setMinHeight(520);
        compactPanels.setPrefHeight(600);
        // Install once, then only reparent when crossing the breakpoint.
        compactMode = true;
        arrange(false);
        widthProperty().addListener((observable, oldWidth, newWidth) -> arrange(newWidth.doubleValue() < 1080));
    }

    private static ScrollPane panelScroll(Region content, double width) {
        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setMinWidth(0);
        scroll.setPrefWidth(width);
        return scroll;
    }

    private void arrange(boolean useCompact) {
        if (compactMode == useCompact) return;
        compactMode = useCompact;
        compactStatus.setVisible(useCompact);
        compactStatus.setManaged(useCompact);
        wide.getChildren().clear();
        compact.getChildren().clear();
        compactPanels.getChildren().clear();
        setCenter(null);
        board.prefHeightProperty().unbind();
        if (useCompact) {
            shop.setMinWidth(0);
            controls.setMinWidth(0);
            shop.setMaxWidth(Double.MAX_VALUE);
            controls.setMaxWidth(Double.MAX_VALUE);
            board.prefHeightProperty().bind(javafx.beans.binding.Bindings.min(
                    compact.widthProperty().subtract(8),
                    javafx.beans.binding.Bindings.max(200, heightProperty().subtract(200))));
            board.setMinHeight(Region.USE_PREF_SIZE);
            compactPanels.getChildren().addAll(shop, controls);
            compact.getChildren().addAll(board, compactPanels);
            setCenter(compactScroll);
        } else {
            shop.setMinWidth(250);
            controls.setMinWidth(300);
            shop.setMaxWidth(250);
            controls.setMaxWidth(300);
            board.setMinHeight(0);
            wide.getChildren().addAll(shop, board, controls);
            setCenter(wide);
        }
    }

    /** Scale tiles, overlays and hit targets together, retaining a square board. */
    private static class BoardViewport extends Region {
        private static final double DESIGN_SIZE = 764;
        private final Group group;
        private final javafx.scene.transform.Scale boardScale = new javafx.scene.transform.Scale();
        private final FruitSquarePane squares;

        BoardViewport(FruitSquarePane squares) {
            this.squares = squares;
            squares.getStyleClass().add("digging-board");
            squares.setMinSize(DESIGN_SIZE, DESIGN_SIZE);
            squares.setPrefSize(DESIGN_SIZE, DESIGN_SIZE);
            squares.setMaxSize(DESIGN_SIZE, DESIGN_SIZE);
            group = new Group(squares);
            group.getTransforms().add(boardScale);
            group.setManaged(false);
            getChildren().add(group);
            setMinWidth(0);
            setPrefWidth(DESIGN_SIZE);
        }

        @Override protected void layoutChildren() {
            squares.resize(DESIGN_SIZE, DESIGN_SIZE);
            squares.layout();
            double size = Math.max(0, Math.min(getWidth(), getHeight()));
            double scale = size / DESIGN_SIZE;
            boardScale.setX(scale);
            boardScale.setY(scale);
            group.setLayoutX((getWidth() - size) / 2);
            group.setLayoutY((getHeight() - size) / 2);
        }
    }
}
