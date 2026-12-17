import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * CafeBillingApp.java
 * Two-screen JavaFX interface: customer details -> order details and bill.
 */
public class CafeBillingApp extends Application {

    private Stage primaryStage;
    private Scene customerScene;
    private Scene orderScene;

    private String customerName;
    private String registrationNumber;
    private Order currentOrder;

    // Form 1 controls
    private TextField nameField;
    private TextField regField;
    private Label customerErrorLabel;

    // Form 2 controls
    private Label customerInfoLabel;
    private TextField itemField;
    private TextField priceField;
    private TextField quantityField;
    private Label orderErrorLabel;
    private Label itemResultLabel;
    private Label quantityResultLabel;
    private Label priceResultLabel;
    private Label totalResultLabel;
    private Label discountResultLabel;
    private Label finalResultLabel;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        customerScene = buildCustomerScene();
        orderScene = buildOrderScene();

        primaryStage.setTitle("Campus Cafe Billing System");
        primaryStage.setScene(customerScene);
        primaryStage.show();
    }

    // ---------------------------------------------------------------
    // Form 1 - Customer Details
    // ---------------------------------------------------------------
    private Scene buildCustomerScene() {
        Label heading = new Label("Form 1 - Customer Details");
        heading.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        nameField = new TextField();
        nameField.setPromptText("Enter customer name");
        regField = new TextField();
        regField.setPromptText("Enter registration number");

        customerErrorLabel = new Label();
        customerErrorLabel.setStyle("-fx-text-fill: red;");

        Button nextButton = new Button("Next");
        nextButton.setOnAction(e -> handleNext());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        grid.add(new Label("Customer Name"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Registration Number"), 0, 1);
        grid.add(regField, 1, 1);

        VBox root = new VBox(15, heading, grid, customerErrorLabel, nextButton);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);

        return new Scene(root, 480, 300);
    }

    private void handleNext() {
        String name = nameField.getText().trim();
        String reg = regField.getText().trim();

        if (name.isEmpty() || reg.isEmpty()) {
            customerErrorLabel.setText("Error: Customer name and registration number cannot be empty.");
            return;
        }

        customerName = name;
        registrationNumber = reg;
        customerErrorLabel.setText("");
        customerInfoLabel.setText("Customer: " + customerName + "   |   Reg. No: " + registrationNumber);
        primaryStage.setScene(orderScene);
    }

    // ---------------------------------------------------------------
    // Form 2 - Order Details
    // ---------------------------------------------------------------
    private Scene buildOrderScene() {
        Label heading = new Label("Form 2 - Order Details");
        heading.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        customerInfoLabel = new Label();

        itemField = new TextField();
        itemField.setPromptText("Enter item");
        priceField = new TextField();
        priceField.setPromptText("Enter price");
        quantityField = new TextField();
        quantityField.setPromptText("Enter quantity");

        orderErrorLabel = new Label();
        orderErrorLabel.setStyle("-fx-text-fill: red;");

        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(10);
        inputGrid.add(new Label("Item Name"), 0, 0);
        inputGrid.add(itemField, 1, 0);
        inputGrid.add(new Label("Unit Price"), 0, 1);
        inputGrid.add(priceField, 1, 1);
        inputGrid.add(new Label("Quantity"), 0, 2);
        inputGrid.add(quantityField, 1, 2);

        // Bill summary labels
        Label summaryHeading = new Label("Bill Summary");
        summaryHeading.setStyle("-fx-font-weight: bold;");
        itemResultLabel = new Label();
        quantityResultLabel = new Label();
        priceResultLabel = new Label();
        totalResultLabel = new Label();
        discountResultLabel = new Label();
        finalResultLabel = new Label();
        finalResultLabel.setStyle("-fx-font-weight: bold;");

        VBox summaryBox = new VBox(8, summaryHeading, itemResultLabel, quantityResultLabel,
                priceResultLabel, totalResultLabel, discountResultLabel, finalResultLabel);
        summaryBox.setPadding(new Insets(0, 0, 0, 30));

        HBox centerRow = new HBox(20, inputGrid, summaryBox);

        Button calculateButton = new Button("Calculate Bill");
        calculateButton.setOnAction(e -> handleCalculate());
        Button backButton = new Button("Back");
        backButton.setOnAction(e -> primaryStage.setScene(customerScene));
        Button clearButton = new Button("Clear");
        clearButton.setOnAction(e -> handleClear());
        Button exitButton = new Button("Exit");
        exitButton.setOnAction(e -> primaryStage.close());

        HBox buttonRow = new HBox(10, calculateButton, backButton, clearButton, exitButton);

        VBox root = new VBox(15, heading, customerInfoLabel, centerRow, orderErrorLabel, buttonRow);
        root.setPadding(new Insets(25));

        return new Scene(root, 700, 420);
    }

    private void handleCalculate() {
        clearResults();

        String item = itemField.getText().trim();
        String priceText = priceField.getText().trim();
        String quantityText = quantityField.getText().trim();

        if (item.isEmpty() || priceText.isEmpty() || quantityText.isEmpty()) {
            orderErrorLabel.setText("Error: Item name, unit price and quantity are required.");
            return;
        }

        double unitPrice;
        try {
            unitPrice = Double.parseDouble(priceText);
        } catch (NumberFormatException ex) {
            orderErrorLabel.setText("Error: Unit price must be a valid number.");
            return;
        }
        if (Double.isNaN(unitPrice) || Double.isInfinite(unitPrice) || unitPrice <= 0) {
            orderErrorLabel.setText("Error: Unit price must be a positive number.");
            return;
        }

        int quantity;
        try {
            quantity = Integer.parseInt(quantityText);
        } catch (NumberFormatException ex) {
            orderErrorLabel.setText("Error: Quantity must be a whole number.");
            return;
        }
        if (quantity <= 0) {
            orderErrorLabel.setText("Error: Quantity must be a positive whole number.");
            return;
        }

        orderErrorLabel.setText("");
        currentOrder = new Order(customerName, item, quantity, unitPrice);

        itemResultLabel.setText("Item: " + currentOrder.getItemName());
        quantityResultLabel.setText("Quantity: " + currentOrder.getQuantity());
        priceResultLabel.setText(String.format("Unit Price: Rs. %.2f", currentOrder.getUnitPrice()));
        totalResultLabel.setText(String.format("Total before discount: Rs. %.2f", currentOrder.calculateTotal()));
        discountResultLabel.setText(String.format("Discount: Rs. %.2f", currentOrder.calculateDiscount()));
        finalResultLabel.setText(String.format("Final payable: Rs. %.2f", currentOrder.calculateFinalAmount()));
    }

    private void handleClear() {
        itemField.clear();
        priceField.clear();
        quantityField.clear();
        orderErrorLabel.setText("");
        clearResults();
    }

    private void clearResults() {
        itemResultLabel.setText("");
        quantityResultLabel.setText("");
        priceResultLabel.setText("");
        totalResultLabel.setText("");
        discountResultLabel.setText("");
        finalResultLabel.setText("");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
