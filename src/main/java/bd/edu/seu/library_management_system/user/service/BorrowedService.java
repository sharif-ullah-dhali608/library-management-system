package bd.edu.seu.library_management_system.user.service;

import bd.edu.seu.library_management_system.admin.model.Book;
import bd.edu.seu.library_management_system.admin.model.Member;
import bd.edu.seu.library_management_system.admin.repository.BookRepository;
import bd.edu.seu.library_management_system.admin.repository.MemberRepository;
import bd.edu.seu.library_management_system.user.model.BorrowedBook;
import bd.edu.seu.library_management_system.user.repository.BorrowedRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BorrowedService {
    private final BorrowedRepository borrowRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public BorrowedService(BorrowedRepository borrowRepository, BookRepository bookRepository, MemberRepository memberRepository) {
        this.borrowRepository = borrowRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    public List<BorrowedBook> getAllBorrows() {
        return borrowRepository.findAll();
    }

    public Optional<BorrowedBook> getBorrowById(int id) {
        return borrowRepository.findById(id);
    }
    public int countCurrentlyBorrowedBooks() {
        return borrowRepository.countByReturnDateIsNull();
    }

    @Transactional
    public BorrowedBook borrowBook(int bookId, int memberId) {
        Optional<Book> bookOptional = bookRepository.findById(bookId);
        Optional<Member> memberOptional = memberRepository.findById(memberId);

        if (bookOptional.isPresent() && memberOptional.isPresent()) {
            Book book = bookOptional.get();
            Member member = memberOptional.get();

            if (book.getQuantity() > 0) {
                BorrowedBook borrow = new BorrowedBook(book, member);
                borrow.setBorrowDate(LocalDate.now());
                borrow.setDueDate(LocalDate.now().plusWeeks(1));
                borrow.setDueDate(LocalDate.now().plusWeeks(1));

                borrowRepository.save(borrow);

                // Decrease the book quantity
                book.setQuantity(book.getQuantity() - 1);
                bookRepository.save(book);

                return borrow;
            } else {
                throw new RuntimeException("Book with ID " + bookId + " is out of stock.");
            }
        } else {
            throw new IllegalArgumentException("Invalid Book ID or Member ID.");
        }
    }

    @Transactional
    public BorrowedBook returnBook(int id) {
        Optional<BorrowedBook> borrowOptional = borrowRepository.findById(id);

        if (borrowOptional.isPresent()) {
            BorrowedBook borrow = borrowOptional.get();
            if (borrow.getReturnDate() == null) {
                borrow.setReturnDate(LocalDate.now());
                borrowRepository.save(borrow);

                // Increase the book quantity
                Book book = borrow.getBook();
                book.setQuantity(book.getQuantity() + 1);
                bookRepository.save(book);

                return borrow;
            } else {
                throw new IllegalStateException("Borrow record with ID " + id + " already has a return date.");
            }
        } else {
            throw new IllegalArgumentException("Invalid Borrow ID.");
        }
    }
    public long countOverdueBooks() {
        List<BorrowedBook> borrowedList = borrowRepository.findAll(); // Assuming you have a repository
        long overdueCount = 0;
        LocalDate today = LocalDate.now();
        for (BorrowedBook borrowed : borrowedList) {
            if (borrowed.getDueDate().isBefore(today)) {
                overdueCount++;
            }
        }
        return overdueCount;
    }

    public void deleteBorrow(int id) {
        borrowRepository.deleteById(id);
    }
}

