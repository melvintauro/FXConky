package fxconky;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import javafx.scene.shape.Rectangle;



public class FXConky extends Application {
	

	Image temperatureImg = new Image(getClass().getResourceAsStream("/images/weather/sunny2.jpeg"));
	Image humidityImg = new Image(getClass().getResourceAsStream("/images/weather/humidity.jpeg"));
	Image uvImg = new Image(getClass().getResourceAsStream("/images/weather/uv.png"));
	Image sunriseImg = new Image(getClass().getResourceAsStream("/images/weather/sunrise.jpeg"));
	Image sunsetImg = new Image(getClass().getResourceAsStream("/images/weather/sunset.png"));
	
	private double xOffset = 0;
    private double yOffset = 0;
    ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    
    @Override
    public void start(Stage  primaryStubStage) {
    	
    	  Stage borderlessStage = new Stage();
    	// 1. Create the UI layout
    	 
    	TabPane tabPane = new TabPane();
    	tabPane.setSide(Side.BOTTOM); 
    	Tab tab1 = new Tab("X");
    	Tab tab2 = new Tab("CURRENCY");
        Tab tab3 = new Tab("STOCK");
        Tab tab4 = new Tab("TIME");
        Tab tab5 = new Tab("WEATHER");
       
    
        // Optional Configuration: Prevent the user from closing this specific tab
        tab1.setClosable(false);
        tab2.setClosable(false);
        tab3.setClosable(false);
        tab4.setClosable(false);
        tab5.setClosable(false);
        // Give the TabPane a custom class name to scope your styles
        tabPane.getStyleClass().add("custom-tab-pane");
       
        
 /*       // Add a simple label inside the widget
       scheduler.scheduleAtFixedRate(() -> {
            // Put your code cycle logic here
        	 ExcelCellReader.fillMap();
        }, 0, 5, TimeUnit.SECONDS); // Initial delay: 0s, Period: 1s */
        
       ExcelCellReader.fillMap();
       
    // Wrap the Image in an ImageView and resize it
       ImageView temperatureIcon = new ImageView(temperatureImg);
        temperatureIcon.setFitWidth(27);
       temperatureIcon.setFitHeight(27);
       Rectangle clip = new Rectangle(27,27);
   	clip.setArcWidth(10) ; // Horizontal corner radius
	clip.setArcHeight(10) ; // Vertical corner radius
       temperatureIcon.setClip(clip);
       temperatureIcon.setPreserveRatio(true);
       
       ImageView HumiditiyIcon = new ImageView(humidityImg);
       HumiditiyIcon.setFitWidth(27);
       HumiditiyIcon.setFitHeight(27);
       Rectangle clip1 = new Rectangle(27,27);
      	clip1.setArcWidth(10) ; // Horizontal corner radius
   	clip1.setArcHeight(10) ; // Vertical corner radius
      HumiditiyIcon.setClip(clip1);
       HumiditiyIcon.setPreserveRatio(true);
       
       ImageView uvIcon = new ImageView(uvImg);
       uvIcon.setFitWidth(27);
       uvIcon.setFitHeight(27);
       Rectangle clip2 = new Rectangle(27,27);
     	clip2.setArcWidth(10) ; // Horizontal corner radius
  	clip2.setArcHeight(10) ; // Vertical corner radius
       uvIcon.setClip(clip2);
       uvIcon.setPreserveRatio(true);
       
       ImageView sunriseIcon = new ImageView(sunriseImg);
       sunriseIcon.setFitWidth(27);
       sunriseIcon.setFitHeight(27);
       Rectangle clip3 = new Rectangle(27,27);
    	clip3.setArcWidth(10) ; // Horizontal corner radius
 	clip3.setArcHeight(10) ; // Vertical corner radius
       sunriseIcon.setClip(clip3);
       sunriseIcon.setPreserveRatio(true);
       
       ImageView sunsetIcon = new ImageView(sunsetImg);
       sunsetIcon.setFitWidth(27);
       sunsetIcon.setFitHeight(27);
       Rectangle clip4 = new Rectangle(27,27);
    	clip4.setArcWidth(10) ; // Horizontal corner radius
 	clip4.setArcHeight(10) ; // Vertical corner radius
 	
       sunsetIcon.setClip(clip4);
       sunsetIcon.setPreserveRatio(true);
        
        Label label = new Label  ("    NASDAQ :  " + ExcelCellReader.stockMap.get("NASDAQ"));
        Label label1 = new Label("DOWJONES :  " + ExcelCellReader.stockMap.get("DOWJONES"));
        Label label2 = new Label("      SENSEX :  " + ExcelCellReader.stockMap.get("SENSEX"));
        Label label3 = new Label("         NIFTY :  " + ExcelCellReader.stockMap.get("NIFTY"));
        Label label4 = new Label("QAR/INR : " + ExcelCellReader.stockMap.get("QAR/INR"));
        Label label5 = new Label("USD/INR : " + ExcelCellReader.stockMap.get("USD/INR"));
        Label label6 = new Label("EUR/INR : " + ExcelCellReader.stockMap.get("EUR/INR"));
        Label label7 = new Label(LocalDate.now().format( DateTimeFormatter.ofPattern("MMM dd, yyyy")));
        Label label8 = new Label(LocalTime.now().format( DateTimeFormatter.ofPattern("HH:mm:ss")));
        Label label9 = new Label("  " + ExcelCellReader.stockMap.get("TEMPERATURE"));
        label9.setGraphic(temperatureIcon);
        
     // Optional: Position the icon relative to the text (LEFT, RIGHT, TOP, BOTTOM)
       label9.setContentDisplay(ContentDisplay.LEFT);
      
       Label label10 = new Label( "  " + ExcelCellReader.stockMap.get("HUMIDTY"));
        label10.setGraphic(HumiditiyIcon);
        // Optional: Position the icon relative to the text (LEFT, RIGHT, TOP, BOTTOM)
          label10.setContentDisplay(ContentDisplay.LEFT);
          
        Label label11= new Label("  "+ ExcelCellReader.stockMap.get("UV"));
        label11.setGraphic(uvIcon);
        // Optional: Position the icon relative to the text (LEFT, RIGHT, TOP, BOTTOM)
          label11.setContentDisplay(ContentDisplay.LEFT);
        Label label12 = new Label("  " + ExcelCellReader.stockMap.get("SUNRISE"));
        label12.setGraphic(sunriseIcon);
        // Optional: Position the icon relative to the text (LEFT, RIGHT, TOP, BOTTOM)
          label12.setContentDisplay(ContentDisplay.LEFT);
        
        Label label13 = new Label("  " + ExcelCellReader.stockMap.get("SUNSET"));
        label13.setGraphic(sunsetIcon);
        // Optional: Position the icon relative to the text (LEFT, RIGHT, TOP, BOTTOM)
          label13.setContentDisplay(ContentDisplay.LEFT);
        
       label.getStyleClass().add("label");
       label1.getStyleClass().add("label"); 
       label2.getStyleClass().add("label");
       label3.getStyleClass().add("label");
       label4.getStyleClass().add("label");
       label5.getStyleClass().add("label");
       label6.getStyleClass().add("label");
       label7.getStyleClass().add("datelabel");
       label8.getStyleClass().add("datelabel");
       label9.getStyleClass().add("weatherlabel");
       label10.getStyleClass().add("weatherlabel");
       label11.getStyleClass().add("weatherlabel");
       label12.getStyleClass().add("weatherlabel");
       label13.getStyleClass().add("weatherlabel");
           
       VBox content1 = new VBox(10);
       content1.setAlignment(Pos.CENTER_LEFT);
       content1.setPadding(new Insets(5));
       content1.getChildren().addAll(label,label1,label2,label3);
       tab3.setContent(content1); // Assign layout node to the tab
       
       VBox content2 = new VBox(10);
       content2.setPadding(new Insets(5));
       content2.setAlignment(Pos.CENTER);
       content2.getChildren().addAll(label4,label5,label6);
       tab2.setContent(content2); // Assign layout node to the tab
      
       VBox content3 = new VBox(10);
       content3.setPadding(new Insets(5));
       content3.setAlignment(Pos.CENTER);
       content3.getChildren().addAll(label7,label8);
       tab4.setContent(content3); // Assign layout node to the tab
       
       VBox content4 = new VBox(10);
       content4.setPadding(new Insets(5));
       content4.setAlignment(Pos.BASELINE_LEFT);
       content4.getChildren().addAll(label9,label10,label11,label12,label13);
       tab5.setContent(content4); // Assign layout node to the tab

        // 2. Enable window dragging (since there is no title bar)
        tabPane.setOnMousePressed(event -> {
            xOffset = event.getSceneX();
            yOffset = event.getSceneY();
        });

        tabPane.setOnMouseDragged(event -> {
            borderlessStage.setX(event.getScreenX() - xOffset);
            borderlessStage.setY(event.getScreenY() - yOffset);
        });
      
        
        tab1.setOnSelectionChanged(event -> {
            if (tab1.isSelected()) {
            	scheduler.shutdown();
            	borderlessStage.close();
                primaryStubStage.close();
            }
        });

       

          // 2a. Add the tabs to the TabPane
       tabPane.getTabs().addAll(tab5,tab4,tab3,tab2, tab1);
        
        // 3. Configure the Scene with a fully transparent fill
     // 5. Setup the Scene and Stage

      
         Scene scene = new Scene(tabPane, 268, 225);
         scene.setFill(Color.TRANSPARENT); 
        

     //4 Thread-safe update (if calling from a background thread)
         Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(600), event -> {
    	   ExcelCellReader.fillMap();
    	 label.setText   ("   NASDAQ : " +   ExcelCellReader.stockMap.get("NASDAQ"));
    	 label1.setText("DOWJONES : " + ExcelCellReader.stockMap.get("DOWJONES"));
    	 label2.setText("     SENSEX  : " + ExcelCellReader.stockMap.get("SENSEX"));
    	 label3.setText("       NIFTY   : " + ExcelCellReader.stockMap.get("NIFTY"));
    	 label4.setText("QAR/INR : " + ExcelCellReader.stockMap.get("QAR/INR"));
    	 label5.setText("USD/INR : " + ExcelCellReader.stockMap.get("USD/INR"));
    	 label6.setText("EUR/INR : " + ExcelCellReader.stockMap.get("EUR/INR"));
    	 label9.setText  ("  " + ExcelCellReader.stockMap.get("TEMPERATURE"));
    	 label10.setText("  " + ExcelCellReader.stockMap.get("HUMIDTY"));
    	 label11.setText("  " + ExcelCellReader.stockMap.get("UV"));
    	 label12.setText("   " + ExcelCellReader.stockMap.get("SUNRISE"));
    	 label13.setText("   " + ExcelCellReader.stockMap.get("SUNSET"));
         })); 
         timeline.setCycleCount(Timeline.INDEFINITE);
         timeline.play();
         
         Timeline timelinedatetime = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
        	 label7.setText(LocalDate.now().format( DateTimeFormatter.ofPattern("MMM dd, yyyy")));
        	 label8.setText(LocalTime.now().format( DateTimeFormatter.ofPattern("hh:mm:ss a")));
         })); 
         timelinedatetime.setCycleCount(Timeline.INDEFINITE);
         timelinedatetime.play();	
         
         
     //4a Load the external CSS file
     scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
     
     // 1. Configure the hidden primary utility stage (keeps taskbar icon hidden)
     primaryStubStage.initStyle(StageStyle.UTILITY);
     primaryStubStage.setOpacity(0);
     primaryStubStage.setX(Double.MAX_VALUE); // Push off-screen
     primaryStubStage.show();

        // 5. Configure the Stage
      
        borderlessStage.initOwner(primaryStubStage);
        borderlessStage.initStyle(StageStyle.TRANSPARENT); // Removes window borders/title bar
        borderlessStage.setScene(scene);
        
     // 2. Find a non-primary screen
        List<Screen> screens = Screen.getScreens();
        Screen primaryScreen = Screen.getPrimary();
        
        Screen targetScreen = screens.stream()
                .filter(s -> !s.equals(primaryScreen))
                .findFirst()
                .orElse(primaryScreen); // Fallback to primary if only 1 monitor exists
     // 3. Position the widget on the secondary screen (e.g., top-left with 50px margin)
        Rectangle2D bounds = targetScreen.getVisualBounds();
        borderlessStage.setX(bounds.getMinX() + 50);
        borderlessStage.setY(bounds.getMinY() + 50);
        
    //    borderlessStage.setX(1000);
   //     borderlessStage.setY(25);
        borderlessStage.setTitle("FX Conky");
        borderlessStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }


  


}
