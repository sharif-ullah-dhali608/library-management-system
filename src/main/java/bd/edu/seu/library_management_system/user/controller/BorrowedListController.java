package bd.edu.seu.library_management_system.user.controller;

import bd.edu.seu.library_management_system.admin.model.Book;
import bd.edu.seu.library_management_system.admin.model.Member;
import bd.edu.seu.library_management_system.admin.service.BookService;
import bd.edu.seu.library_management_system.admin.service.MemberService;
import bd.edu.seu.library_management_system.user.model.BorrowedBook;
import bd.edu.seu.library_management_system.user.service.BorrowedService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;
@Controller
public class BorrowedListController {
    private final BorrowedService borrowedService;
    private final BookService bookService;
    private final MemberService memberService;


    public BorrowedListController(BorrowedService borrowedService, BookService bookService, MemberService memberService) {
        this.borrowedService = borrowedService;
        this.bookService = bookService;
        this.memberService = memberService;
    }

    @GetMapping("borrows/list")
    public String getAllBorrows(Model model) {
        List<BorrowedBook> borrow = borrowedService.getAllBorrows();
        List<Book> books = bookService.getAllBooks();
        List<Member> members = memberService.getAllMembers();
        model.addAttribute("borrows", borrow);
        model.addAttribute("book", books);
        model.addAttribute("member", members);
        return "user/html/borrowsList"; // Assuming you have a Thymeleaf template named 'list.html' in a 'borrow' directory
    }
    @GetMapping("borrows/list/{id}")
    public ResponseEntity<BorrowedBook> getBorrowById(@PathVariable int id) {
        Optional<BorrowedBook> borrow = borrowedService.getBorrowById(id);
        return borrow.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }



}
