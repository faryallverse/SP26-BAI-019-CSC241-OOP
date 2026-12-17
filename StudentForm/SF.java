import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * StudentFormApp.java
 * Built from the whiteboard sketch:
 *   Screen 1: three labelled text fields + Save and Exit buttons (Exit -> System.exit(0))
 *   Screen 2: shows the saved name (big label) + a list of all saved entries + Back button
 */
public class SF extends Application {

    // The main window, kept so we can swap screens (scenes) later.
    private Stage stage;
    // Screen 1 (the input form) and Screen 2 (the result/list screen).
    private Scene formScene, resultScene;

    // The three input boxes from the sketch.
    private TextField regField, nameField, deptField;
    // Shows validation errors on screen 1.
    private Label errorLabel;

    // Big label on screen 2 that displays the saved name (the "Muneeb" box in the sketch).
    private Label nameDisplay;
    // The list data; ListView watches this and refreshes automatically when items are added.
    private final ObservableList<String> entries = FXCollections.observableArrayList();

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;               // remember the window
        formScene = buildFormScene();       // build screen 1
        resultScene = buildResultScene();   // build screen 2

        stage.setTitle("Student Form");     // window title
        stage.setScene(formScene);          // start on screen 1
        stage.show();                       // display the window
    }

    // ------------------------------------------------------------
    // SCREEN 1: the form (left box in the sketch)
    // ------------------------------------------------------------
    private Scene buildFormScene() {
        // Labels + text fields. NOTE: the left edge of the photo was cut off, so these
        // label names are my best guess. Change the strings to whatever your sketch says.
        regField = new TextField();
        nameField = new TextField();
        deptField = new TextField();

        // GridPane = rows/columns: labels in column 0, fields in column 1.
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.add(new Label("Reg No"), 0, 0);
        grid.add(regField, 1, 0);
        grid.add(new Label("Name"), 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(new Label("Department"), 0, 2);
        grid.add(deptField, 1, 2);

        // Red label for error messages.
        errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");

        // The two buttons at the bottom of the sketch.
        Button saveButton = new Button("Save");
        Button exitButton = new Button("Exit");

        // Save: validate, store the data, then go to screen 2.
        saveButton.setOnAction(e -> handleSave());
        // Exit: exactly what the board shows - System.exit(0) inside a lambda.
        exitButton.setOnAction(e -> System.exit(0));

        // Put the buttons side by side.
        HBox buttons = new HBox(10, saveButton, exitButton);
        buttons.setAlignment(Pos.CENTER);

        // Stack everything vertically.
        VBox root = new VBox(15, grid, errorLabel, buttons);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);

        return new Scene(root, 400, 280);
    }

    // Runs when Save is clicked.
    private void handleSave() {
        String reg = regField.getText().trim();
        String name = nameField.getText().trim();
        String dept = deptField.getText().trim();

        // Don't allow empty fields.
        if (reg.isEmpty() || name.isEmpty() || dept.isEmpty()) {
            errorLabel.setText("Error: all fields are required.");
            return;
        }

        errorLabel.setText("");                                  // clear old error
        entries.add(reg + "  |  " + name + "  |  " + dept);      // add a row to the list
        nameDisplay.setText(name);                               // show the name on screen 2

        // Empty the form so it is ready for the next entry.
        regField.clear();
        nameField.clear();
        deptField.clear();

        stage.setScene(resultScene);                             // switch to screen 2
    }

    // ------------------------------------------------------------
    // SCREEN 2: result + list + Back (middle and right boxes in the sketch)
    // ------------------------------------------------------------
    private Scene buildResultScene() {
        // Top box in the sketch: the saved name, underlined.
        nameDisplay = new Label();
        nameDisplay.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-underline: true;");

        // Bottom box in the sketch: a list of saved entries.
        ListView<String> listView = new ListView<>(entries);
        listView.setPrefHeight(150);

        // Back button from the middle box: returns to screen 1.
        Button backButton = new Button("Back");
        backButton.setOnAction(e -> stage.setScene(formScene));

        VBox root = new VBox(15, nameDisplay, listView, backButton);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);

        return new Scene(root, 450, 320);
    }

    // Program entry point: launch() starts JavaFX, which then calls start().
    public static void main(String[] args) {
        launch(args);
    }
}
