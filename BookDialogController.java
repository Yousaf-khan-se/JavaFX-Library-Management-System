package application;

import java.util.Optional;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;

public class Q1_DialogueBoxController {

    @FXML
    private TextField titleTextField;

    @FXML
    private TextField authorTextField;

    @FXML
    private TextField isbnTextField;

    @FXML
    private CheckBox availabilityCheckBox;

    private Stage dialogStage;
    private String title;
    private String author;
    private String isbn;
    private boolean availability;
    
    public void setValuesFromRow(String title, String author, String isbn, boolean availability) {
        titleTextField.setText(title);
        authorTextField.setText(author);
        isbnTextField.setText(isbn);
        availabilityCheckBox.setSelected(availability);
    }
    
    @FXML
    private void okButtonClicked() {
        
        title = titleTextField.getText();
        author = authorTextField.getText();
        isbn = isbnTextField.getText();
        availability = availabilityCheckBox.isSelected();
        
        if (title.isEmpty() || author.isEmpty() || isbn.isEmpty()) {
            showInformationMessage("Please fill in all fields.", Alert.AlertType.ERROR);
            return; 
        }
        
        if (!isbn.matches("\\d{13}")) {
        	showInformationMessage("ISBN must consist of 13 digits.", Alert.AlertType.ERROR);
            return;
        }

        closeDialog();
    }


    @FXML
    private void cancelButtonClicked() {
        title = null;
        author = null;
        isbn = null;
        availability = false;
        closeDialog();
    }

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailability() {
        return availability;
    }

    private void closeDialog() {
        dialogStage.close();
    }
    
    public static void showInformationMessage(String message, Alert.AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait(); 
    }
    
    public static boolean showConfirmation(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation Dialog");
        alert.setHeaderText(message);
        alert.setContentText("This action cannot be undone.");

        ButtonType buttonTypeYes = new ButtonType("Yes");
        ButtonType buttonTypeNo = new ButtonType("No");
        alert.getButtonTypes().setAll(buttonTypeYes, buttonTypeNo);

        ButtonType result = alert.showAndWait().orElse(ButtonType.CANCEL);
        return result == buttonTypeYes;
    }
    
    @FXML
    public static String promptInput(String fieldText) {
        TextInputDialog dialog = new TextInputDialog();
        String input = ""; // Initialize to a default value

        dialog.setTitle("Enter Input");
        dialog.setHeaderText("Please enter " + fieldText + ":");
        dialog.setContentText(fieldText + ":");

        Optional<String> result = dialog.showAndWait();
        if (result.isPresent()) {
            input = result.get();
        }

        return input;
        
    }
}