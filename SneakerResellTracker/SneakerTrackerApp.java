import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

import java.io.*;

public class SneakerTrackerApp extends Application{
	
//Making an object of InventoryManager (the class that stores objects in an ArrayList called items)
	private InventoryManager manager = new InventoryManager();

//Creating a scrollable list for the description and selection of sneakers
	private ListView<String> list = new ListView<>();

//Creating a label to print total profit
	private Label totalProfitL = new Label();

//Creating variables for stage and scenes
	private Stage stage;
	private Scene mainScene;
	private Scene addScene;

//Creating text fields for five basic fields of the Sneaker (User is gonna enter these when a new sneaker is being saved)
	private TextField brandNameF = new TextField();
	private TextField nameF = new TextField();
	private TextField sizeF = new TextField();
	private TextField conditionF = new TextField();
	private TextField purchaseCostF = new TextField();

//The stage function
	public void start(Stage primaryStage){
		stage = primaryStage;

	//Loading the saved data
		//Checking if a file exists for this app (If it has been run before, there will be a file)
		if(new File("SneakerInventory.ser").exists()){
			try{
				manager.loadFromFile("SneakerInventory.ser");
			}
			catch(Exception e){
			//Calling the function alert()
				alert("Could not load any saved data");
			}
		}

		mainScene = buildMainScene();
		addScene = buildAddScene();
		refresh();

		//Creating a lambda expression for whenever the user closes the window
		stage.setOnCloseRequest(c -> {
			try{
			//Calling the saveToFile function from InventoryManager to save any changes to the data before closing the window
				manager.saveToFile("SneakerInventory.ser");
			}
			catch(Exception e){
				alert("Could not save data");
			}
		});

		stage.setTitle("SNEAKER RESELL TRACKER");
		stage.setScene(mainScene);
		stage.show();
	}

//Function for main scene
	private Scene buildMainScene(){
	//Adding buttons for the five tasks
		Button addS = new Button("Add Sneaker");
		Button sellS = new Button("Sell Sneaker");
		Button deleteS = new Button("Delete Sneaker");

	//Creating lambda expressions for what will happen when a button gets clicked
		addS.setOnAction(e -> stage.setScene(addScene));
		sellS.setOnAction(e -> sellSS());
		deleteS.setOnAction(e -> deleteSS());

		HBox buttons = new HBox(10, addS, sellS, deleteS);
		VBox screen1 = new VBox(10, new Label("Sneaker Inventory"), list, totalProfitL, buttons);
		screen1.setPadding(new Insets(15));
		
		return new Scene(screen1, 800, 450);
	}

//Function to tell other functions which sneaker from the list is selected
	private Sneaker selectedS(){
	//Getting the index of the row of the list which is selected (1st row = index 0)
		int index = list.getSelectionModel().getSelectedIndex();
		//getSelectionModel() gives the object that stores the selected row
		//getSelectedIndex() gives the index of that row

	//If no row is selected, the index will be -1, as 1st row has index = 0
		if(index < 0){
			alert("Select a sneaker first");
			return null;
		}
		
		//getItems() gives an ArrayList called items and get(index) gives the Item at that particular index
		//Downcasting an object of type Item to Sneaker
		return (Sneaker) manager.getItems().get(index);
	}

//Function for whenever Sell Sneaker is clicked
	private void sellSS(){
		Sneaker s = selectedS();

		if(s == null){
			return;
		}

		//Creating a dialog box for the user to enter sale price
		TextInputDialog priceBox = new TextInputDialog();
		priceBox.setHeaderText("Sale Price (Rs.)= ");
		
		priceBox.showAndWait().ifPresent(text -> {
			try{
				s.sell(Double.parseDouble(text));
				refresh();
			}
			catch(Exception e){
				alert("Could not sell");
			}
		});
	}

//Function for whenever Delete Sneaker is clicked
	private void deleteSS(){
		Sneaker s = selectedS();
		
		if(s != null){
			manager.removeItem(s);
			refresh();
		}
	}

//Function to refresh every time a change is made
	private void refresh(){
		list.getItems().clear();
		double totalProfit = 0.0;

		for(Item item : manager.getItems()){
			Sneaker s = (Sneaker) item;
			String line = s.getId() + " | " + s.getDescription() + " | " + s.getPurchaseCost();

			if(s.isSold()){
				line += String.format(" | Sold for %.2f | Profit = %.2f", s.getSalePrice(), s.calculateProfit());
				totalProfit += s.calculateProfit();
			}
			list.getItems().add(line);
		} 
		totalProfitL.setText(String.format("Total Profit= %.2f", totalProfit));
	}

//Function for add scene
	private Scene buildAddScene(){
		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(10);
		grid.addRow(0, new Label("Brand Name: "), brandNameF);
		grid.addRow(1, new Label("Sneaker Name: "), nameF);
		grid.addRow(2, new Label("Sneaker Size: "), sizeF);
		grid.addRow(3, new Label("Condition: "), conditionF);
		grid.addRow(4, new Label("Purchase Price (Rs.): "), purchaseCostF);
		
		Button saveS = new Button("Save");
		Button cancel = new Button("Cancel");
		saveS.setOnAction(e -> saveS());
		cancel.setOnAction(e -> stage.setScene(mainScene));

		VBox screen2 = new VBox(10, new Label("Add a new Sneaker"), grid, saveS, cancel);
		screen2.setPadding(new Insets(15));

		return new Scene(screen2, 800, 450);
	}

//Function for when a new sneaker is saved from the add scene
	private void saveS(){
		try{
			double price = Double.parseDouble(purchaseCostF.getText());
			Sneaker s = new Sneaker(manager.nextId(), brandNameF.getText(), nameF.getText(), sizeF.getText(), conditionF.getText(), price);
			manager.addItem(s);

			refresh();
			
			stage.setScene(mainScene);
		}
		catch(Exception e){
			alert("Make sure all fields are accurate");
		}
	}

//Alert function that shows errors in a pop-up box
	private void alert(String errorMsg){
		Alert alertBox = new Alert(Alert.AlertType.INFORMATION, errorMsg);
		alertBox.showAndWait();
	}

//Main function
	public static void main(String[] args){
		launch(args);
	}

}