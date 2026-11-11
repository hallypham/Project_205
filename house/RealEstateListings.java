package house;

/**
 * RealEstateListings class creates a GUI for users to search for houses based on their criteria.
 * 
 * @author Ly Ha Pham
 * @version 11-10-2026
 */

import javafx.application.*;
import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.geometry.*;
import javafx.stage.*;
import java.util.*;

public class RealEstateListings extends Application {
  // -------------------------------------------------------------------------------------------
  /* List attributes and their types */
  HouseList availableHouses = new HouseList("houses.txt");
  ArrayList<House> list = new ArrayList<>();  // List to store houses that satisfy the criteria
  Button find = new Button("Find my dream house!");
  Button another = new Button("Not my dream - find me another!");

  // -------------------------------------------------------------------------------------------
  /**
   * The start method initializes the main window of the application.
   * 
   * @param state Stage represents the main window of the application
   * @return none
   */
  @Override
  public void start(Stage stage) {
    // HBox
    HBox hBox = new HBox(10);

    // Buttons
    find.setOnAction(e -> {
      findingScene(stage);
    });

    another.setDisable(true);

    // Add all buttons to hBox
    hBox.getChildren().addAll(find, another);

    // Set the scene
    hBox.setAlignment(Pos.CENTER);
    Scene scene = new Scene(hBox);
    stage.setScene(scene);
    stage.show();
  }

  // -------------------------------------------------------------------------------------------
  /**
   * The findingScene void method creates the scene for users to input their criteria and find 
   * houses that satisfy the criteria.
   * 
   * @param state Stage represents the main window of the application
   * @return none
   */
  public void findingScene(Stage stage) {
    // VBox
    VBox vBox = new VBox(10);

    // Title
    Label title = new Label("Real Estate Listings");
    title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
    title.setAlignment(Pos.CENTER);
    vBox.getChildren().addAll(title);

    // GridPane
    GridPane gPane = new GridPane();
    gPane.setHgap(10);
    gPane.setVgap(10);

    TextField minPrice = new TextField();
    TextField maxPrice = new TextField();
    TextField minArea = new TextField();
    TextField maxArea = new TextField();
    TextField minBeds = new TextField();
    TextField maxBeds = new TextField();

    gPane.add(new Label("Minimum Price"), 0, 0);
    gPane.add(minPrice, 1, 0);
    gPane.add(new Label("Maximum Price"), 0, 1);
    gPane.add(maxPrice, 1, 1);
    gPane.add(new Label("Minimum Area"), 0, 2);
    gPane.add(minArea, 1, 2);
    gPane.add(new Label("Maximum Area"), 0, 3);
    gPane.add(maxArea, 1, 3);
    gPane.add(new Label("Minimum Beds"), 0, 4);
    gPane.add(minBeds, 1, 4);
    gPane.add(new Label("Maximum Beds"), 0, 5);
    gPane.add(maxBeds, 1, 5);

    // Buttons
    find.setOnAction(e -> {
      int minP, maxP, minA, maxA, minB, maxB;
      minP = parseTF(minPrice, 0);
      maxP = parseTF(maxPrice, Integer.MAX_VALUE);
      minA = parseTF(minArea, 0);
      maxA = parseTF(maxArea, Integer.MAX_VALUE);
      minB = parseTF(minBeds, 0);
      maxB = parseTF(maxBeds, Integer.MAX_VALUE);

      Criteria c = new Criteria(minP, maxP, minA, maxA, minB, maxB);
      list = availableHouses.getSatisfiedHouses(c);

      GridPane.setColumnSpan(gPane, 6);
      gPane.add(chosenHomeTF(), 0, 6, 2, 1);

      find.setDisable(true);
      another.setDisable(false);
    });

    another.setOnAction(e -> {
      minPrice.setEditable(false);
      maxPrice.setEditable(false);
      minArea.setEditable(false);
      maxArea.setEditable(false);
      minBeds.setEditable(false);
      maxBeds.setEditable(false);
      gPane.add(chosenHomeTF(), 0, 6, 2, 1);
    });

    HBox hBox = new HBox(10); // HBox for buttons
    hBox.getChildren().addAll(find, another);

    Button reset = new Button("Reset");
    reset.setOnAction(e -> {
      find.setDisable(false);
      another.setDisable(true);
      list = new ArrayList<>();
      findingScene(stage);
    });

    // Set the scene
    gPane.setAlignment(Pos.CENTER);
    hBox.setAlignment(Pos.CENTER);
    reset.setAlignment(Pos.CENTER);
    vBox.getChildren().addAll(gPane, hBox, reset);
    vBox.setAlignment(Pos.CENTER);
    Scene scene = new Scene(vBox);
    stage.setScene(scene);
    stage.show();
  }

  // -------------------------------------------------------------------------------------------
  /**
   * The parseTF int method parses the text from a TextField and returns an integer value. 
   * 
   * @param tf TextField represents the input field
   * @param value int represents the default value
   * @return int represents the parsed integer value or the default value
   */
  public static int parseTF(TextField tf, int value) {
    if (tf.getText().isBlank())
      return value;
    else {
      String text = tf.getText().trim();  // Remove leading and trailing spaces
      try {
        return Integer.parseInt(text);
      }
      catch (NumberFormatException e) {
        tf.setText(text + " - Invalid input!");
        return value;
      }
    }
  }

  // -------------------------------------------------------------------------------------------
  /**
   * The chosenHomeTF method creates a HBox containing a TextField for displaying the chosen home.
   * 
   * @param none
   * @return HBox represents the container for the chosen home TextField
   */
  public HBox chosenHomeTF() {
    HBox hBox = new HBox(10);
    hBox.getChildren().addAll(new Label("Chosen Home"));

    TextField chosen = new TextField();
    chosen.setText(chosingHouse());
    chosen.setEditable(false);

    hBox.getChildren().addAll(chosen);
    hBox.setAlignment(Pos.CENTER);
    return hBox;
  }

  // -------------------------------------------------------------------------------------------
  /**
   * The chosingHouse method randomly selects a house from the list of available houses.
   * 
   * @param none
   * @return String represents the details of the selected house
   */
  public String chosingHouse() {
    // If there's nothing in the list
    if (list.size() == 0)
      return "No available houses!";

    // Random chosing
    int random = (int) (Math.random() * list.size()); // Math.random() is a value in [0.0,1.0)
    String selectedHouse = list.get(random).toString();
    list.remove(random);
    return selectedHouse;
  }

  // -------------------------------------------------------------------------------------------
  /** Main method */
  public static void main(String[] args) {
    launch(args);
  }
}
