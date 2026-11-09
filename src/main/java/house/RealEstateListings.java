package house;

import javafx.application.*;
import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.control.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.geometry.*;
import javafx.stage.*;
import java.util.*;

public class RealEstateListings extends Application {
  HouseList availableHouses = new HouseList("houses.txt");
  ArrayList<House> list = new ArrayList<>();

  @Override
  public void start(Stage stage) {
    // HBox
    HBox hBox = new HBox(10);

    // Buttons
    Button find = new Button("Find my dream house!");
    find.setOnAction(e -> {
      findingScene(stage);
    });

    Button another = new Button("Not my dream - find me another!");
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
    Button find = new Button("Find my dream house!");
    find.setOnAction(e -> {
      GridPane.setColumnSpan(gPane, 6);
      gPane.add(chosenHomeTF(minPrice, maxPrice, minArea, maxArea, minBeds, maxBeds), 0, 6, 2, 1);
      find.setDisable(true);
    });

    Button another = new Button("Not my dream - find me another!");
    another.setOnAction(e -> {

    });

    Button reset = new Button("Reset");
    reset.setOnAction(e -> {
      findingScene(stage);
    });

    // Set the scene
    vBox.getChildren().addAll(gPane, new HBox(find, another), reset);
    Scene scene = new Scene(vBox);
    stage.setScene(scene);
    stage.show();
  }

  public HBox chosenHomeTF(TextField minP, TextField maxP, TextField minA, TextField maxA, TextField minB, TextField maxB) {
    HBox hBox = new HBox(10);
    hBox.getChildren().addAll(new Label("Chosen Home"));

    TextField chosen = new TextField();
    chosen.setText(chosingHouse(minP, maxP, minA, maxA, minB, maxB));
    chosen.setEditable(false);
    hBox.getChildren().addAll(chosen);

    hBox.setAlignment(Pos.CENTER);
    return hBox;
  }

  public String chosingHouse(TextField minPrice, TextField maxPrice, TextField minArea, TextField maxArea, TextField minBeds, TextField maxBeds) {
    // Get the house from the availableHouses
    Criteria c = new Criteria(Integer.parseInt(minPrice.getText()), Integer.parseInt(maxPrice.getText()), Integer.parseInt(minArea.getText()), Integer.parseInt(maxArea.getText()), Integer.parseInt(minBeds.getText()), Integer.parseInt(maxBeds.getText()));
    ArrayList<House> satisfiedList = new ArrayList<>();
    satisfiedList = availableHouses.getSatisfiedHouses(c);
    int n = satisfiedList.size();

    // Random chosing
    for (int k = 0; k < n; k++) {
      k = (int) (Math.random() * n);
    }

    // Insert the ouput house into the list
    return "";
  }

  public static void main(String[] args) {
    launch(args);
  }
}
