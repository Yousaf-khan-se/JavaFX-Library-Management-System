package application;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.SortType;
import javafx.scene.control.TableView;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class I228797_Q1_Controller {

    @FXML
    private Label status_bar;

    @FXML
    private Menu file;

    @FXML
    private TableView<Q1_Books> table;
    
    public TableView<Q1_Books> getTableView()
    {
    	return table;
    }

    @FXML
    private TableColumn<Q1_Books, Integer> table_id;

    @FXML
    private TableColumn<Q1_Books, String> table_title;

    @FXML
    private TableColumn<Q1_Books, String> table_author;

    @FXML
    private TableColumn<Q1_Books, String> table_isbn;

    @FXML
    private TableColumn<Q1_Books, Boolean> table_availability;
    
    private Q1_BooksDBController booksDBController;
    
    public I228797_Q1_Controller() throws ClassNotFoundException {
        booksDBController = new Q1_BooksDBController(table, table_id, table_title, table_author, table_isbn, table_availability, status_bar);
        booksDBController.connectToDatabase();
    }
    
    private void populateDataInTableView(String SearchedAttribute, String byAttribute) {
    	
    	sortColumn(table_id);
    	booksDBController.FillTableViewColumns();
    	booksDBController.getDataFromDatabase(SearchedAttribute, byAttribute);
    }
    
    
    
    @FXML
    public void menu_file_new() {
        System.out.println("new is clicked");
        table.getItems().clear();
    }

    @FXML
    public void menu_file_open() {
        System.out.println("open is clicked");
    }

    @FXML
    public void menu_file_save() {
        System.out.println("save is clicked");
    }

    @FXML
    public void menu_file_saveAs() {
        System.out.println("saveAs is clicked");
    }

    @FXML
    public void menu_file_exit() {
        System.out.println("exit is clicked");
        Stage stage = (Stage) table.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void menu_edit_AddBook() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Q1_Dialogue.fxml"));
            Parent root = loader.load();
            
            Stage dialogStage = new Stage();
            dialogStage.setTitle("Add Book");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(table.getScene().getWindow());

            Q1_DialogueBoxController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            
            Scene scene = new Scene(root);
            dialogStage.setScene(scene);
            dialogStage.showAndWait();
            
            String title = controller.getTitle();
            String author = controller.getAuthor();
            String isbn = controller.getIsbn();
            boolean availability = controller.isAvailability();
            
            if(title == null || author == null)
            	return;
            
            if(booksDBController.insertBook(title, author, isbn, availability))
            {
            	status_bar.setTextFill(Color.RED);
            	status_bar.setText("The book "+ title + " has been inserted successfully!  :)");
            }
            else
            {
            	status_bar.setTextFill(Color.BLUE);
            	status_bar.setText("The book "+ title + " could not be inserted due to database issue!  :(");
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void menu_edit_EditBook() {
    	
        String id = Q1_DialogueBoxController.promptInput("book id");
        if(!id.isEmpty())
        populateDataInTableView(id, "id");
        
        ObservableList<Q1_Books> items = table.getItems();

        Q1_Books book = null;
        if (!items.isEmpty()) {
        	book = items.get(0);
        }

        if (items.isEmpty() || book == null) {
            status_bar.setTextFill(Color.RED);
            status_bar.setText("Book is not Found");
            return;
        }

        System.out.println("EditBook is clicked");
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Q1_Dialogue.fxml"));
            Parent root = loader.load();
            
            Stage dialogStage = new Stage();
            dialogStage.setTitle("Edit Book");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(table.getScene().getWindow());

            Q1_DialogueBoxController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            controller.setValuesFromRow(book.getTitle(), book.getAuthor(), book.getIsbn(), book.isAvailability());
            
            Scene scene = new Scene(root);
            dialogStage.setScene(scene);
            dialogStage.showAndWait();
            
            String title = controller.getTitle();
            String author = controller.getAuthor();
            String isbn = controller.getIsbn();
            boolean availability = controller.isAvailability();
            
            if(title == null || author == null)
            	return;
            
            if(booksDBController.updateBook(title, author, isbn, availability, book.getId()))
            {
            	status_bar.setTextFill(Color.RED);
            	status_bar.setText("The book "+ title + " has been updated successfully!  :)");
            }
            else
            {
            	status_bar.setTextFill(Color.BLUE);
            	status_bar.setText("The book "+ title + " could not be updated due to database issue!  :(");
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void menu_edit_DeleteBook() {
    	String input = Q1_DialogueBoxController.promptInput("book title");
    	
    	if(Q1_DialogueBoxController.showConfirmation("Are you sure you want to delete " + input))
    	{
    		if(booksDBController.deleteBook(input))
        	{
            	status_bar.setText("The book "+ input + " has been deleted successfully!  :)");
            	status_bar.setTextFill(Color.BLUE);
            }
            else
            {
            	status_bar.setText("The book "+ input + " could not be find!  :(");
            	status_bar.setTextFill(Color.RED);
            }
    	}
    }

    @FXML
    public void menu_view_ViewAllBooks() {
        System.out.println("ViewAllBooks is clicked");
        populateDataInTableView(null, null);
    }

    @FXML
    public void menu_view_SearchByID() {
        System.out.println("SearchByID is clicked");
        String id = Q1_DialogueBoxController.promptInput("book id");
        if(!id.isEmpty())
        populateDataInTableView(id, "id");
    }
    
    @FXML
    public void menu_view_SearchByTitle() {
        System.out.println("SearchByTitle is clicked");
        String title = Q1_DialogueBoxController.promptInput("book title");
        if(!title.isEmpty())
        populateDataInTableView(title, "title");
    }
    
    @FXML
    public void menu_view_SearchByAuthor() {
        System.out.println("SearchByAuthor is clicked");
        String author = Q1_DialogueBoxController.promptInput("book author");
        if(!author.isEmpty())
        populateDataInTableView(author, "author");
    }
    
    
    private void sortColumn(TableColumn<Q1_Books, ?> column) {
        column.setSortType(SortType.ASCENDING);
        
        table.getSortOrder().clear();
        table.getSortOrder().add(column);
        
        table.sort();
    }
    
    
    @FXML
    public void menu_sort_sortById() {
        System.out.println("SortById is clicked");
        sortColumn(table_id);
    }
    
    @FXML
    public void menu_sort_sortByTitle() {
        System.out.println("SortByTitle is clicked");
        sortColumn(table_title);
    }
    
    @FXML
    public void menu_sort_sortByAuthor() {
        System.out.println("SortByAuthor is clicked");
        sortColumn(table_author);
    }
   
    @FXML
    public void menu_sort_sortByISBN() {
        System.out.println("SortByISBN is clicked");
        sortColumn(table_isbn);
    }
    
    public void menu_contextMenu_edit() {
    	Q1_Books book = table.getSelectionModel().getSelectedItem();
    	
    	if(book == null)
    	{
    		status_bar.setTextFill(Color.RED);
        	status_bar.setText("No Book is Selected for Edit");
    	}
    	else
    	{
    		try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("Q1_Dialogue.fxml"));
                Parent root = loader.load();
                
                Stage dialogStage = new Stage();
                dialogStage.setTitle("Edit Book");
                dialogStage.initModality(Modality.WINDOW_MODAL);
                dialogStage.initOwner(table.getScene().getWindow());

                Q1_DialogueBoxController controller = loader.getController();
                controller.setDialogStage(dialogStage);
                controller.setValuesFromRow(book.getTitle(), book.getAuthor(), book.getIsbn(), book.isAvailability());
                
                Scene scene = new Scene(root);
                dialogStage.setScene(scene);
                dialogStage.showAndWait();
                
                String title = controller.getTitle();
                String author = controller.getAuthor();
                String isbn = controller.getIsbn();
                boolean availability = controller.isAvailability();
                
                if(title == null || author == null)
                	return;
                
                if(booksDBController.updateBook(title, author, isbn, availability, book.getId()))
                {
                	status_bar.setTextFill(Color.RED);
                	status_bar.setText("The book "+ title + " has been updated successfully!  :)");
                }
                else
                {
                	status_bar.setTextFill(Color.BLUE);
                	status_bar.setText("The book "+ title + " could not be updated due to database issue!  :(");
                }
                
            } catch (IOException e) {
                e.printStackTrace();
            }
    	}
    	populateDataInTableView(null, null);
    }
    
    public void menu_contextMenu_delete() {
    	Q1_Books book = table.getSelectionModel().getSelectedItem();
    	
    	if(book == null)
    	{
    		status_bar.setTextFill(Color.RED);
        	status_bar.setText("No Book is Selected for Edit");
    	}
    	else
    	{
    		if(Q1_DialogueBoxController.showConfirmation("Are you sure you want to delete " + book.getTitle()))
        	{
        		if(booksDBController.deleteBook(book.getTitle()))
            	{
                	status_bar.setText("The book "+ book.getTitle() + " has been deleted successfully!  :)");
                	status_bar.setTextFill(Color.BLUE);
                }
                else
                {
                	status_bar.setText("The book "+ book.getTitle() + " could not be find!  :(");
                	status_bar.setTextFill(Color.RED);
                }
        	}
    	}
    	populateDataInTableView(null, null);
    }
}
