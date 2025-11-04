package com.tarea.controller;

import com.tarea.util.MenuNavegacion;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
public class HomeController {

    @GetMapping
    public String getHomePage() {
        return """
                <html>
                <head>
                <meta charset='UTF-8'>
                <title>Home</title>
                </head>
                <body style='font-family:Arial; text-align:center; margin-top:50px;'>
                    %s
                    <h1>Home</h1>
                </body>
                </html>
                """.formatted(MenuNavegacion.getMenu());
    }
}