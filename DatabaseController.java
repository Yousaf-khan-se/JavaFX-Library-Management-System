package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.paint.Color;

public class Q1_BooksDBController {
	
	private Connection connection;
    private Label status_bar;
    private TableView<Q1_Books> table;
    private TableColumn<Q1_Books, Integer> table_id;
    private TableColumn<Q1_Books, String> table_title;
    private TableColumn<Q1_Books, String> table_author;
    private TableColumn<Q1_Books, String> table_isbn;
    private TableColumn<Q1_Books, Boolean> table_availability;

    Q1_BooksDBController(TableView<Q1_Books> table, TableColumn<Q1_Books, Integer> table_id,
                         TableColumn<Q1_Books, String> table_title, TableColumn<Q1_Books, String> table_author,
                         TableColumn<Q1_Books, String> table_isbn, TableColumn<Q1_Books, Boolean> table_availability,
                         Label status_bar) {
        connection = null;
        this.table = table;
        this.table_id = table_id;
        this.table_title = table_title;
        this.table_author = table_author;
        this.table_isbn = table_isbn;
        this.table_availability = table_availability;
        this.status_bar = status_bar;
    }
	
	public void connectToDatabase() throws ClassNotFoundException {
        try {
            String url = "jdbc:sqlserver://DESKTOP-MBDMDNQ\\SQLEXPRESS;databaseName=Sessional;integratedSecurity=true;encrypt=false;";
            connection = DriverManager.getConnection(url);
            System.out.println("Successfully Connected to Database");
        } catch (SQLException e) {
        	System.out.println("DataBase not Connected");
            e.printStackTrace();
        }
    }

    public boolean insertBook(String title, String author, String isbn, boolean availability) {
        String query = "INSERT INTO books (title, author, isbn, availability) VALUES (?, ?, ?, ?)";
        boolean inserted = false;

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, title);
            preparedStatement.setString(2, author);
            preparedStatement.setString(3, isbn);
            preparedStatement.setBoolean(4, availability);
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Book inserted successfully");
                inserted =  true;
            } else {
                System.out.println("Failed to insert book");
                inserted = false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
		return inserted;
    }
    
    public boolean updateBook(String title, String author, String isbn, boolean availability, int id) {
        String query = "UPDATE books SET title = ?, author = ?, isbn = ?, availability = ? WHERE id = ?";
        boolean updated = false;

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, title);
            preparedStatement.setString(2, author);
            preparedStatement.setString(3, isbn);
            preparedStatement.setBoolean(4, availability);
            preparedStatement.setInt(5, id);
            
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Book updated successfully");
                updated =  true;
            } else {
                System.out.println("Failed to update book");
                updated = false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return updated;
    }
    
    public boolean deleteBook(String title) {
        String query = "DELETE FROM books WHERE title = ?";
        boolean deleted = false;

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, title);
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Book deleted successfully");
                deleted = true;
            } else {
                System.out.println("Failed to delete book");
                deleted = false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return deleted;
    }
    
    public void FillTableViewColumns() {
        table_id.setCellValueFactory(cellData -> cellData.getValue().idProperty().asObject());
        table_title.setCellValueFactory(cellData -> cellData.getValue().titleProperty());
        table_author.setCellValueFactory(cellData -> cellData.getValue().authorProperty());
        table_isbn.setCellValueFactory(cellData -> cellData.getValue().isbnProperty());
        table_availability.setCellValueFactory(cellData -> cellData.getValue().availabilityProperty());
    }

    public void getDataFromDatabase(String SearchedAttribute, String byAttribute) {
        try {
            table.getItems().clear();

            String query;
            boolean isEmpty = true;
            if(SearchedAttribute == null)
            query = "SELECT * FROM books";
            else
            query = "SELECT * FROM books WHERE " + byAttribute + " = '" + SearchedAttribute + "';";
            	
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Q1_Books book = new Q1_Books(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("author"),
                        resultSet.getString("isbn"),
                        resultSet.getBoolean("availability")
                );
                String title = book.getTitle();
                if (title != null && !title.isEmpty()) {
                    isEmpty = false;
                    table.getItems().add(book);
                }
            }
            if(isEmpty)
            {
            	status_bar.setTextFill(Color.RED);
            	status_bar.setText("No Results Found");
            }
            else
            {
            	status_bar.setTextFill(Color.BLUE);
            	status_bar.setText("Results Found  :)");
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
        	System.out.println("Data is not fetched");
            e.printStackTrace();
        }
    }
}
