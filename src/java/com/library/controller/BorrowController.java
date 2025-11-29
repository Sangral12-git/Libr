package com.library.controller;

import com.library.dao.BorrowDAO;
import com.library.model.Borrow;
import com.library.model.User;
import java.util.List;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class BorrowController {

    BorrowDAO borrowDAO = new BorrowDAO();

    // ISSUE BOOK
    @RequestMapping("/issueBook")
    public String issueBook(@RequestParam int bookId, HttpSession session) {

        User u = (User) session.getAttribute("currentUser");

        boolean ok = borrowDAO.issueBook(u.getId(), bookId);

        if (!ok) {
            return "redirect:/user?error=OutOfStock";
        }

        return "redirect:/user";
    }

    // RETURN BOOK
    @RequestMapping("/returnBook")
    public String returnBook(@RequestParam int borrowId,
                             @RequestParam int bookId) {

        borrowDAO.returnBook(borrowId, bookId);
        return "redirect:/userBorrowed";
    }

    // SHOW BORROW HISTORY
    @RequestMapping("/userBorrowed")
    public ModelAndView history(HttpSession session) {

        User u = (User) session.getAttribute("currentUser");

        List<Borrow> list = borrowDAO.getBorrowHistory(u.getId());

        ModelAndView mv = new ModelAndView("user-borrowed");
        mv.addObject("history", list);

        return mv;
    }
}
