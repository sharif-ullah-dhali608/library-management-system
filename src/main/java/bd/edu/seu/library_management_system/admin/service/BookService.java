package bd.edu.seu.library_management_system.admin.service;

import bd.edu.seu.library_management_system.admin.model.Book;
import bd.edu.seu.library_management_system.admin.model.Member;
import bd.edu.seu.library_management_system.admin.repository.BookRepository;
import bd.edu.seu.library_management_system.user.model.BorrowedBook;
import bd.edu.seu.library_management_system.user.service.BorrowedService;
import jakarta.transaction.Transactional;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final BorrowedService borrowedService;


    public BookService(BookRepository bookRepository, BorrowedService borrowedService) {
        this.bookRepository = bookRepository;
        this.borrowedService = borrowedService;
    }

    public Book saveBook(Book book, MultipartFile file) throws IOException {
//        book.setImage(Base64.getEncoder().encodeToString(file.getBytes()));
        Book saveBook = bookRepository.save(book);
        return saveBook;
    }
//    public List<Book> getAllCustomers() {
//        return (List<Book>) bookRepository.findAll();
//    }




    public Optional<Book> getByImage(int id){
        return bookRepository.findById(id);
    }


    public Book get(int id) {
        return bookRepository.findById(id).orElse(null);
    }

    public Book getBookById(int id) {
        return bookRepository.findById(id).orElse(null);
    }

    public void delete(int id) {
        bookRepository.deleteById(id);
    }



    public List<Book> getAllBooks() {
        return (List<Book>) bookRepository.findAll();
    }



    public List<Book> searchBooks(String searchTerm) {
        return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(searchTerm, searchTerm);
    }
    public long getTotalBooks() {
        List<Book> allBooks = bookRepository.findAll();
        long totalQuantity = 0;
        for (Book book : allBooks) {
            totalQuantity += book.getQuantity();
        }
        return totalQuantity;
    }


    public long getAvailableBooks() {
        List<Book> allBooks = bookRepository.findAll();
        long totalAvailableQuantity = 0;
        for (Book book : allBooks) {
            totalAvailableQuantity += book.getQuantity();
        }

        long currentlyBorrowedCount = borrowedService.countCurrentlyBorrowedBooks();
        totalAvailableQuantity -= currentlyBorrowedCount;

        return Math.max(0, totalAvailableQuantity);
    }
    public Book updateBooks(Book book) {
        return bookRepository.save(book);
    }



//    public long countNewArrivals(int days) {
//
//        List<Book> allBooks = bookRepository.findAll();  // Assuming you have a BookRepository
//        long newArrivalsCount = 0;
//        LocalDate cutoffDate = LocalDate.now().minusDays(days);
//
//        for (Book book : allBooks) {
//            if (book.getDateAdded().isAfter(cutoffDate) || book.getDateAdded().isEqual(cutoffDate)) {
//                newArrivalsCount++;
//            }
//        }
//        return newArrivalsCount;
//
//    }

//    public long countNewArrivals(int days) {
//        LocalDate cutoffDate = LocalDate.now().minusDays(days);
//        long newArrivalsCount = 0;
//        List<Book> allBooks = bookRepository.findAll();
//
//        for (Book book : allBooks) {
//            LocalDate dateAdded = book.getDateAdded(); // Get the dateAdded
//            if (dateAdded != null && (dateAdded.isAfter(cutoffDate) || dateAdded.isEqual(cutoffDate))) {
//                newArrivalsCount++;
//            }
//        }
//        return newArrivalsCount;
//    }

}
