package fxconky;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class TransparentPinnedWindow extends Application {

    private double xOffset = 0;
    private double yOffset = 0;

    @Override
    public void start(Stage primaryStage) {
        // 1. Remove OS window decorations to allow transparency
        primaryStage.initStyle(StageStyle.TRANSPARENT);

        // --- Custom Title Bar ---
        Label titleLabel = new Label("Floating Widget");
        titleLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // 2. Pin / Unpin ToggleButton
        ToggleButton pinButton = new ToggleButton("📌 Pin");
        pinButton.setStyle("-fx-background-color: rgba(255, 255, 255, 0.2); -fx-text-fill: white; -fx-cursor: hand;");
        
        pinButton.setOnAction(e -> {
            boolean isPinned = pinButton.isSelected();
            primaryStage.setAlwaysOnTop(isPinned);
            
            if (isPinned) {
                pinButton.setText("📌 Pinned");
                pinButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-cursor: hand;");
            } else {
                pinButton.setText("📌 Pin");
                pinButton.setStyle("-fx-background-color: rgba(255, 255, 255, 0.2); -fx-text-fill: white; -fx-cursor: hand;");
            }
        });

        // Close button (required since default window controls are hidden)
        Button closeButton = new Button("✕");
        closeButton.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-cursor: hand;");
        closeButton.setOnAction(e -> primaryStage.close());

        HBox titleBar = new HBox(10, titleLabel, spacer, pinButton, closeButton);
        titleBar.setAlignment(Pos.CENTER_LEFT);
        titleBar.setPadding(new Insets(8, 10, 8, 12));
        titleBar.setStyle("-fx-background-color: rgba(0, 0, 0, 0.4); -fx-background-radius: 10 10 0 0;");

        // --- Main Content Area ---
        Label contentLabel = new Label("Click 'Pin' to keep this window\nabove all other applications.");
        contentLabel.setStyle("-fx-text-fill: #E0E0E0;");
        
        VBox contentBox = new VBox(contentLabel);
        contentBox.setPadding(new Insets(15));
        contentBox.setAlignment(Pos.CENTER);
        VBox.setVgrow(contentBox, Priority.ALWAYS);

        // 3. Root Container with semi-transparent background
        VBox root = new VBox(titleBar, contentBox);
        root.setStyle(
            "-fx-background-color: rgba(30, 30, 30, 0.75); " +
            "-fx-background-radius: 10; " +
            "-fx-border-color: rgba(255, 255, 255, 0.2); " +
            "-fx-border-radius: 10; " +
            "-fx-border-width: 1;"
        );

        // 4. Enable window dragging via the title bar
        titleBar.setOnMousePressed(event -> {
            xOffset = event.getSceneX();
            yOffset = event.getSceneY();
        });
        titleBar.setOnMouseDragged(event -> {
            primaryStage.setX(event.getScreenX() - xOffset);
            primaryStage.setY(event.getScreenY() - yOffset);
        });

        // 5. Set Scene fill to TRANSPARENT
        Scene scene = new Scene(root, 300, 180);
        scene.setFill(Color.TRANSPARENT);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
