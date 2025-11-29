package com.library.controller;

import com.library.dao.BookDAO;
import com.library.model.Book;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class BookController {

    BookDAO dao = new BookDAO();

   
    // ---------------------------
    // ADD BOOK FORM
    // ---------------------------
    @RequestMapping("/addBookForm")
    public String addBookForm() {
        return "admin-add"; // JSP page
    }

    // ---------------------------
    // ADD BOOK SUBMIT
    // ---------------------------
    @RequestMapping(value="/addBook", method=RequestMethod.POST)
    public String addBook(
            @RequestParam String title,
            @RequestParam String author,
            @RequestParam String isbn,
            @RequestParam int quantity
    ) {

        Book b = new Book();
        b.setTitle(title);
        b.setAuthor(author);
        b.setIsbn(isbn);
        b.setQuantity(quantity);

        dao.addBook(b);

        return "redirect:/admin";
    }

    // ---------------------------
    // EDIT BOOK FORM
    // ---------------------------
    @RequestMapping("/editBookForm")
    public ModelAndView editBookForm(@RequestParam int id) {

        Book b = dao.getBook(id);

        ModelAndView mv = new ModelAndView("admin-edit");
        mv.addObject("book", b);

        return mv;
    }

    // ---------------------------
    // UPDATE BOOK SUBMIT
    // ---------------------------
    @RequestMapping(value="/updateBook", method=RequestMethod.POST)
    public String updateBook(
            @RequestParam int id,
            @RequestParam String title,
            @RequestParam String author,
            @RequestParam String isbn,
            @RequestParam int quantity
    ) {

        Book b = new Book();
        b.setId(id);
        b.setTitle(title);
        b.setAuthor(author);
        b.setIsbn(isbn);
        b.setQuantity(quantity);

        dao.updateBook(b);

        return "redirect:/admin";
    }

    // ---------------------------
    // DELETE BOOK
    // ---------------------------
    @RequestMapping("/deleteBook")
    public String deleteBook(@RequestParam int id) {

        dao.deleteBook(id);

        return "redirect:/admin";
    }

    // ---------------------------
    // USER VIEW ALL BOOKS
    // ---------------------------
    @RequestMapping("/books")
    public ModelAndView listBooks() {

        List<Book> list = dao.getAllBooks();

        ModelAndView mv = new ModelAndView("books");
        mv.addObject("books", list);

        return mv;
    }
}
