package fxconky;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class ColorPickerDemo extends Application {

    @Override
    public void start(Stage stage) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));

        // 1. Initialize with a default color (defaults to Color.WHITE if empty)
        ColorPicker colorPicker = new ColorPicker(Color.CORNFLOWERBLUE);
        Label statusLabel = new Label("Selected Color: #6495ED");

        // 2. Listen for color selection changes
        colorPicker.setOnAction(event -> {
            Color c = colorPicker.getValue();
            String hex = String.format("#%02X%02X%02X",
                (int) (c.getRed() * 255),
                (int) (c.getGreen() * 255),
                (int) (c.getBlue() * 255));
            
            root.setStyle("-custom-theme-color: " + hex + ";");
    
        
        
  
      
            statusLabel.setText("Selected Color: " + c.toString());
            
            // Apply color to the VBox background
            root.setBackground(new Background(
                new BackgroundFill(c, CornerRadii.EMPTY, Insets.EMPTY)
            ));
        });

        root.getChildren().addAll(colorPicker, statusLabel);
        stage.setScene(new Scene(root, 350, 200));
        stage.setTitle("JavaFX ColorPicker");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
