package com.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String home() {
        return "index"; // WEB-INF/jsp/index.jsp
    }

    @RequestMapping("/index")
    public String index() {
        return "index"; 
    }
}
