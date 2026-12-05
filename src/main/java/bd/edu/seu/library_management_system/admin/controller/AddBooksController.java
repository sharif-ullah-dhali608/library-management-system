package bd.edu.seu.library_management_system.admin.controller;

import bd.edu.seu.library_management_system.admin.model.Book;
import bd.edu.seu.library_management_system.admin.service.BookService;
import bd.edu.seu.library_management_system.admin.service.FileUploadService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import java.io.IOException;


@Controller
public class AddBooksController {

    private final BookService bookService;

    public AddBooksController(BookService bookService) {
        this.bookService = bookService;
    }
    @GetMapping("/books/add")
    public String showAddForm(Model model) {
        Book book = new Book();
        model.addAttribute("book", book);
        model.addAttribute("book", new Book());
        return "admin/addBooks";
    }


    @PostMapping("/add-book")
    public String addBook(@ModelAttribute Book book, BindingResult bindingResult, RedirectAttributes redirectAttributes, @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) throws IOException {
        if(bindingResult.hasErrors()) {
            return "admin/addBooks";
        }

        if(imageFile != null && !imageFile.isEmpty()) {
            String fileName = StringUtils.cleanPath(imageFile.getOriginalFilename());
            book.setImage(fileName);
            Book savedBook = bookService.saveBook(book, imageFile);
            String uploadDir = "book-photos/" + savedBook.getId();
            FileUploadService.saveFile(uploadDir, fileName, imageFile);
        } else {
            bookService.saveBook(book, imageFile);
        }

        redirectAttributes.addFlashAttribute("message", "Customer saved successfully");
        return "redirect:/";
    }


    }





