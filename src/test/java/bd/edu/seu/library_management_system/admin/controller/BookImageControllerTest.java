package bd.edu.seu.library_management_system.admin.controller;

import bd.edu.seu.library_management_system.admin.model.Book;
import bd.edu.seu.library_management_system.admin.service.BookService;
import bd.edu.seu.library_management_system.admin.service.MemberService;
import bd.edu.seu.library_management_system.user.service.BorrowedService;
import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BookImageControllerTest {

    @Test
    void updatingWithoutANewImageKeepsTheExistingImage() throws Exception {
        BookService bookService = mock(BookService.class);
        Book existingBook = new Book();
        existingBook.setId(12);
        existingBook.setImage("existing-cover.jpg");
        when(bookService.get(12)).thenReturn(existingBook);

        DashBoardController controller = new DashBoardController(
                bookService, mock(BorrowedService.class), mock(MemberService.class));
        Book submittedBook = new Book();
        submittedBook.setId(12);
        submittedBook.setTitle("Updated title");

        assertEquals("redirect:/", controller.updateBook(submittedBook, null));

        verify(bookService).updateBooks(argThat(
                book -> "existing-cover.jpg".equals(book.getImage())));
    }

    @Test
    void addingWithoutAnImageStillSavesTheBook() throws Exception {
        BookService bookService = mock(BookService.class);
        AddBooksController controller = new AddBooksController(bookService);
        Book book = new Book();
        when(bookService.saveBook(book, null)).thenReturn(book);

        assertEquals(
                "redirect:/",
                controller.addBook(
                        book,
                        new BeanPropertyBindingResult(book, "book"),
                        new RedirectAttributesModelMap(),
                        null));

        verify(bookService).saveBook(book, null);
    }
}
