package com.library.controller;

import com.library.dao.UserDAO;
import com.library.model.User;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class AuthController {

    UserDAO dao = new UserDAO();

    // SHOW LOGIN PAGE
    @RequestMapping("/login")
    public String showLogin() {
        return "login";  // loads WEB-INF/jsp/login.jsp
    }

    // SHOW REGISTER PAGE
    @RequestMapping("/register")
    public String showRegister() {
        return "register"; // loads WEB-INF/jsp/register.jsp
    }

    // REGISTER NEW USER
    @RequestMapping(value = "/registerUser", method = RequestMethod.POST)
    public ModelAndView register(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String role
    ) {

        User u = new User();
        u.setFullName(fullName);
        u.setEmail(email);
        u.setUsername(username);
        u.setPassword(password);
        u.setRole(role);

        boolean saved = dao.register(u);

        if (saved) {
            return new ModelAndView("redirect:/index");
        } else {
            ModelAndView mv = new ModelAndView("register");
            mv.addObject("error", "Username already exists!");
            return mv;
        }
    }

    // LOGIN USER WITH ROLE-BASED REDIRECTION
    @RequestMapping(value = "/loginUser", method = RequestMethod.POST)
    public ModelAndView login(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session
    ) {

        User u = dao.login(username, password);

        if (u == null) {
            ModelAndView mv = new ModelAndView("login");
            mv.addObject("error", "Invalid username or password!");
            return mv;
        }

        // Store user in session
        session.setAttribute("currentUser", u);

        // ROLE BASED REDIRECT
        if (u.getRole().equalsIgnoreCase("LIBRARIAN")) {
            return new ModelAndView("redirect:/admin");
        } else {
            return new ModelAndView("redirect:/user");
        }
    }

    // LOGOUT
    @RequestMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/index";
    }
}
