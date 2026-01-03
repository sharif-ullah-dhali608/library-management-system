package bd.edu.seu.library_management_system.admin.model;

import bd.edu.seu.library_management_system.user.model.BorrowedBook;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String title;
    private String author;
    private String isbn;
//    private String publisher;
//    private Integer publicationYear;
//    private String language;
//    private String edition;
    private int quantity;
    private String description;
    private String category;

    private  String image;


//     private String photosImagePath;




    @OneToMany(mappedBy = "book")
    private List<BorrowedBook> borrows;

    public Book(List<BorrowedBook> borrows) {
        this.borrows = borrows;
    }
    public Book() {
    }

    public Book(int id, String title, String author, String isbn, int quantity, String description, String category, String image, String photosImagePath, List<BorrowedBook> borrows) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.quantity = quantity;
        this.description = description;
        this.category = category;
        this.image = image;
//        this.photosImagePath = photosImagePath;
        this.borrows = borrows;
    }

    //    public Book(String author, String isbn, String publisher, Integer publicationYear, String language, String edition, int quantity, String description, String category, String image, String photosImagePath, List<BorrowedBook> borrows, String title) {
//        this.author = author;
//        this.isbn = isbn;
//        this.publisher = publisher;
//        this.publicationYear = publicationYear;
//        this.language = language;
//        this.edition = edition;
//        this.quantity = quantity;
//        this.description = description;
//        this.category = category;
//        this.image = image;
//        this.photosImagePath = photosImagePath;
//        this.borrows = borrows;
//        this.title = title;
//    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

//    public String getPublisher() {
//        return publisher;
//    }
//
//    public void setPublisher(String publisher) {
//        this.publisher = publisher;
//    }
//
//    public Integer getPublicationYear() {
//        return publicationYear;
//    }
//
//    public void setPublicationYear(Integer publicationYear) {
//        this.publicationYear = publicationYear;
//    }
//
//    public String getLanguage() {
//        return language;
//    }
//
//    public void setLanguage(String language) {
//        this.language = language;
//    }
//
//    public String getEdition() {
//        return edition;
//    }
//
//    public void setEdition(String edition) {
//        this.edition = edition;
//    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getPhotosImagePath() {
        if (this.id == 0 || this.image == null || this.image.trim().isEmpty()) {
            return "/images/avatar-default.jpg";
        }
        return "/book-photos/" + this.id + "/" + this.image;
    }
//    public String getPhotosImagePath() {
//        return photosImagePath;
//    }

//    public void setPhotosImagePath(String photosImagePath) {
//        this.photosImagePath = photosImagePath;
//    }

    public List<BorrowedBook> getBorrows() {
        return borrows;
    }

    public void setBorrows(List<BorrowedBook> borrows) {
        this.borrows = borrows;
    }
}
