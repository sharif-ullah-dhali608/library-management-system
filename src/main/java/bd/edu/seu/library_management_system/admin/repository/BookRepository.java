package bd.edu.seu.library_management_system.admin.repository;

import bd.edu.seu.library_management_system.admin.model.Book;
import bd.edu.seu.library_management_system.user.model.BorrowedBook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {
    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author);
    int countByQuantityGreaterThan(int quantity);




}
