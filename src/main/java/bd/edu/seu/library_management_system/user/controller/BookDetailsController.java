package bd.edu.seu.library_management_system.user.controller;

import bd.edu.seu.library_management_system.admin.model.Book;
import bd.edu.seu.library_management_system.admin.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class BookDetailsController {
    private final BookService bookService;

    public BookDetailsController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/view/details/{id}")
    public String getBookDetails(@PathVariable int id, Model model) {
        Book book = bookService.getBookById(id);

        if (book != null) {
            model.addAttribute("book", book);
            model.addAttribute("books", bookService.getAllBooks());
            return "user/html/bookDetails";
        } else {
            model.addAttribute("errorMessage", "Book not found");
        return "user/html/bookDetails";}
    }
}
