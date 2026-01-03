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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
public class BorrowController {
    private final BookService bookService;
    private final MemberService memberService;
    private final BorrowedService borrowedService;

    public BorrowController(BookService bookService, MemberService memberService, BorrowedService borrowedService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.borrowedService = borrowedService;
    }

    @GetMapping("/borrow/add")
    public String showBorrowFrom(Model model) {
        List<Book> books = bookService.getAllBooks();
        List<Member> members = memberService.getAllMembers();
        model.addAttribute("borrow", new BorrowedBook());
        model.addAttribute("books", books);
        model.addAttribute("members", members);
        model.addAttribute("title", "Borrow Book");
        return "user/html/borrows";
    }

    @PostMapping("/borrow/add")
    public String borrowBook(@RequestParam("bookId") int bookId, @RequestParam("memberId") int memberId) {
        try {
            borrowedService.borrowBook(bookId, memberId);
            return "redirect:/borrows/list";
        } catch (IllegalArgumentException e) {
            return "redirect:/borrows/new?error=" + e.getMessage();
        } catch (RuntimeException e) {
            return "redirect:/borrows/new?error=" + e.getMessage();
        }
    }




}
