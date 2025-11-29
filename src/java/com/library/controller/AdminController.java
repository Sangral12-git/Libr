package com.library.controller;

import com.library.dao.BookDAO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class AdminController {

    BookDAO dao = new BookDAO();

    // ONLY dashboard remains here
    @RequestMapping("/admin")
    public ModelAndView adminDashboard() {
        ModelAndView mv = new ModelAndView("admin-dashboard");
        mv.addObject("books", dao.getAllBooks());
        return mv;
    }
}
