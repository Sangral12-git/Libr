package com.library.controller;

import com.library.dao.BorrowDAO;
import com.library.dao.BookDAO;
import com.library.model.Borrow;
import com.library.model.User;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class UserController {

    BorrowDAO borrowDAO = new BorrowDAO();
    BookDAO bookDAO = new BookDAO();

    // USER DASHBOARD - SHOW AVAILABLE BOOKS
    @RequestMapping("/user")
    public ModelAndView userDashboard() {

        ModelAndView mv = new ModelAndView("user-dashboard");
        mv.addObject("books", bookDAO.getAllBooks());

        return mv;
    }

    // SHOW BORROWED BOOKS + RETURN BUTTON
    @RequestMapping("/myBorrowedBooks")
    public ModelAndView myBorrowedBooks(HttpSession session) {

        User u = (User) session.getAttribute("currentUser");

        if (u == null) {
            return new ModelAndView("redirect:/login");
        }

        List<Borrow> list = borrowDAO.getBorrowHistory(u.getId());

        ModelAndView mv = new ModelAndView("user-borrowed");
        mv.addObject("history", list);

        return mv;
    }

   @RequestMapping("/user/returnBook")
public String returnBook(
        @RequestParam int borrowId,
        @RequestParam int bookId,
        HttpSession session) {

    borrowDAO.returnBook(borrowId, bookId);

    User u = (User) session.getAttribute("currentUser");

    return "redirect:/myBorrowedBooks?userId=" + u.getId();
}
}
