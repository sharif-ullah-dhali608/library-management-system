package bd.edu.seu.library_management_system.admin.controller;

import bd.edu.seu.library_management_system.admin.model.Book;
import bd.edu.seu.library_management_system.admin.service.BookService;
import bd.edu.seu.library_management_system.admin.service.FileUploadService;
import bd.edu.seu.library_management_system.admin.service.MemberService;
import bd.edu.seu.library_management_system.user.service.BorrowedService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.http.HttpStatus;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;



@Controller
public class DashBoardController {
    private final BookService bookService;
    private final BorrowedService borrowedService;

    public DashBoardController(BookService bookService, BorrowedService borrowedService, MemberService memberService) {
        this.bookService = bookService;
        this.borrowedService = borrowedService;
        this.memberService = memberService;
    }
    private final MemberService memberService;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("books", new ArrayList<Book>());
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        long totalBooks = bookService.getTotalBooks();
        model.addAttribute("totalBooks", totalBooks);
        long availableBooks = bookService.getAvailableBooks();
        model.addAttribute("availableBooks", availableBooks);
        long totalMember = memberService.getTotalMemberCount();
        model.addAttribute("totalMember", totalMember);
        int currentlyBorrowedCount = borrowedService.countCurrentlyBorrowedBooks();
        model.addAttribute("borrowedBooks", currentlyBorrowedCount);
        long overdueBooksCount = borrowedService.countOverdueBooks();
        model.addAttribute("overdueBooks", overdueBooksCount);
//        long newArrivalsCount = bookService.countNewArrivals(7);
//        model.addAttribute("newArrivals", newArrivalsCount);
        return "admin/dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        return dashboard(model);
    }


//@GetMapping("/books/edit/{id}")
//public String editBook(Model model, @PathVariable("id") int id ) {
//    Book book = bookService.get(id);
//    model.addAttribute("book", book);
//    return "admin/edit-book";
//}

    @GetMapping("/books/edit/{id}")
    public String editBook(Model model, @PathVariable("id") int id ) {
        Book book = bookService.get(id);
        model.addAttribute("book", book);
        System.out.println("Book ID: " + id);
        if (book != null) {
            System.out.println("Book Title: " + book.getTitle());
            System.out.println("Book photosImagePath: " + book.getPhotosImagePath()); // <--- CHECK THIS VALUE
        } else {
            System.out.println("Book with ID " + id + " not found.");
        }
        return "admin/edit-book";
    }

    @PostMapping("/books/update")
    public String updateBook(@ModelAttribute Book book, @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) throws IOException {
        Book existingBook = bookService.get(book.getId());
        if (existingBook == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        }

        if (imageFile != null && !imageFile.isEmpty()) {
            String fileName = StringUtils.cleanPath(imageFile.getOriginalFilename());
            book.setImage(fileName);
            FileUploadService.saveFile("book-photos/" + book.getId(), fileName, imageFile);
        } else {
            book.setImage(existingBook.getImage());
        }

        bookService.updateBooks(book);
        return "redirect:/";
    }


    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable("id") int id) {
        bookService.delete(id);
        return "redirect:/";
    }



    @GetMapping("/books")
    public String searchListBooks(@RequestParam(value = "searchTerm", required = false) String searchTerm, Model model) {
        List<Book> books = List.of();
        if (searchTerm != null && !searchTerm.isEmpty()) {
            books = bookService.searchBooks(searchTerm);
            model.addAttribute("searchTerm", searchTerm);
        } else {

        }
        model.addAttribute("books", books);
        return "redirect:/";
    }


}
