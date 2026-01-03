package bd.edu.seu.library_management_system.user.repository;

import bd.edu.seu.library_management_system.user.model.BorrowedBook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BorrowedRepository extends JpaRepository<BorrowedBook, Integer> {
    int countByReturnDateIsNull();
//    List<BorrowedBook> findByBookId(int id);
//List<BorrowedBook> borrowedList = findAll();
 @Query("SELECT b FROM BorrowedBook b WHERE b.dueDate < :today")
  List<BorrowedBook> findOverdueBooks(LocalDate today);

}
