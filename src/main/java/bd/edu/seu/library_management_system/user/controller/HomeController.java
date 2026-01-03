package bd.edu.seu.library_management_system.user.controller;

import bd.edu.seu.library_management_system.admin.service.BookService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final BookService bookService;
    public HomeController(BookService bookService) {
        this.bookService = bookService;
    }
    @GetMapping("/home")
    public String showHomePage(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "user/html/homePage";
    }

    @GetMapping("/user/home")
    public String showUserHome(Model model) {
        return showHomePage(model);
    }

}
