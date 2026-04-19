package application;

import javafx.beans.property.*;

public class Q1_Books {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty title = new SimpleStringProperty();
    private final StringProperty author = new SimpleStringProperty();
    private final StringProperty isbn = new SimpleStringProperty();
    private final BooleanProperty availability = new SimpleBooleanProperty();

    public Q1_Books() {
    }

    public Q1_Books(int id, String title, String author, String isbn, boolean availability) {
        setId(id);
        setTitle(title);
        setAuthor(author);
        setIsbn(isbn);
        setAvailability(availability);
    }

    public int getId() {
        return id.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public String getTitle() {
        return title.get();
    }

    public StringProperty titleProperty() {
        return title;
    }

    public String getAuthor() {
        return author.get();
    }

    public StringProperty authorProperty() {
        return author;
    }

    public String getIsbn() {
        return isbn.get();
    }

    public StringProperty isbnProperty() {
        return isbn;
    }

    public boolean isAvailability() {
        return availability.get();
    }

    public BooleanProperty availabilityProperty() {
        return availability;
    }

    // Setters
    public void setId(int id) {
        this.id.set(id);
    }

    public void setTitle(String title) {
        this.title.set(title);
    }

    public void setAuthor(String author) {
        this.author.set(author);
    }

    public void setIsbn(String isbn) {
        this.isbn.set(isbn);
    }

    public void setAvailability(boolean availability) {
        this.availability.set(availability);
    }
}
