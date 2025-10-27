package com.ed.your_safety_24.controller.common;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/") // Handles root path ("http://localhost:8080/")
    public String home() {
        return "index";
    }
}

