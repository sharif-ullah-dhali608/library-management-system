package bd.edu.seu.library_management_system.user.controller;

import bd.edu.seu.library_management_system.admin.model.Member;
import bd.edu.seu.library_management_system.admin.service.BookService;
import bd.edu.seu.library_management_system.admin.service.MemberService;
import bd.edu.seu.library_management_system.user.model.BorrowedBook;
import bd.edu.seu.library_management_system.user.repository.BorrowedRepository;
import bd.edu.seu.library_management_system.user.service.BorrowedService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@Controller
//@RequestMapping("/user/borrows")
public class ReturnBookController {
    private final BookService bookService;
    private final BorrowedService borrowedService;
    private final MemberService memberService;

    public ReturnBookController(BookService bookService, BorrowedRepository borrowedRepository, BorrowedService borrowedService, MemberService memberService) {
        this.bookService = bookService;
        this.borrowedService = borrowedService;

        this.memberService = memberService;
    }

//    @GetMapping("/return/{id}")
//    public String showReturnConfirmation(@PathVariable int id, Model model) {
//        Optional<BorrowedBook> borrowOptional = borrowedService.getBorrowById(id);
//        borrowOptional.ifPresent(borrow -> model.addAttribute("borrowedBooks", borrow));
//        model.addAttribute("title", "Confirm Return"); // Set the title for the page
//        return "user/html/returnBook";
//    }


    @GetMapping("/return/{id}")
    public String showReturnConfirmation(@PathVariable int id, Model model) {
        Optional<BorrowedBook> borrowOptional = borrowedService.getBorrowById(id);
        if (borrowOptional.isPresent()) {
            BorrowedBook borrowedBook = borrowOptional.get();
            model.addAttribute("borrowedBooks", borrowedBook);
        } else {
            model.addAttribute("errorMessage", "Borrowed book with ID " + id + " not found.");
            return "redirect:/return{id}";
        }
        return "/user/html/returnBook";
    }
@PostMapping("/return/book")
public String backReturnBook(@RequestParam(name = "borrowedBookId") int id) {
    try {
        borrowedService.returnBook(id);
        borrowedService.deleteBorrow(id);

        return "redirect:/borrows/list";
    } catch (IllegalArgumentException | IllegalStateException e) {
        return "redirect:/borrows?error=" + e.getMessage();
    }
}

    @GetMapping("/delete/{id}")
    public String deleteBorrow(@PathVariable int id) {
        borrowedService.deleteBorrow(id);
        return "redirect:/borrows";
    }

}
