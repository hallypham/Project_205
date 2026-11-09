package house;

import javafx.application.*;
import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.control.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.geometry.*;
import javafx.stage.*;
import java.util.*;

public class RealEstateListings extends Application {
  HouseList availableHouses = new HouseList("houses.txt");
  ArrayList<House> list = new ArrayList<>();
  Button find = new Button("Find my dream house!");
  Button another = new Button("Not my dream - find me another!");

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
    Scene scene = new Scene(hBox);
    stage.setScene(scene);
    stage.show();
  }

  public void findingScene(Stage stage) {
    // VBox
    VBox vBox = new VBox();

    // Title
    Label title = new Label("Real Estate Listings");
    title.setAlignment(Pos.CENTER);
    vBox.getChildren().addAll(title);

    // GridPane
    GridPane gPane = new GridPane();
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
      setDefaultValues(minPrice, maxPrice, minArea, maxArea, minBeds, maxBeds);
      // if (minPrice.getText().isBlank() || maxPrice.getText().isBlank() || minArea.getText().isBlank() || maxArea.getText().isBlank() || minBeds.getText().isBlank() || maxBeds.getText().isBlank()) {}
      
      Criteria c = new Criteria(Integer.parseInt(minPrice.getText()), Integer.parseInt(maxPrice.getText()), Integer.parseInt(minArea.getText()), Integer.parseInt(maxArea.getText()), Integer.parseInt(minBeds.getText()), Integer.parseInt(maxBeds.getText()));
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

    Button reset = new Button("Reset");
    reset.setOnAction(e -> {
      find.setDisable(false);
      another.setDisable(true);
      list = new ArrayList<>();
      findingScene(stage);
    });

    // Set the scene
    vBox.getChildren().addAll(gPane, new HBox(find, another), reset);
    vBox.setAlignment(Pos.CENTER);
    Scene scene = new Scene(vBox);
    stage.setScene(scene);
    stage.show();
  }

  public void setDefaultValues(TextField minP, TextField maxP, TextField minA, TextField maxA, TextField minB, TextField maxB) {
    switch () {}
  }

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

  public String chosingHouse() {
    // If there's nothing in the list:
    if (list.size() == 0)
      return "No available houses!";

    // Random chosing
    int random = (int) (Math.random() * list.size()); // Math.random() is a value in [0.0,1.0)
    String selectedHouse = list.get(random).toString();
    list.remove(random);
    return selectedHouse;
  }

  public static void main(String[] args) {
    launch(args);
  }
}
