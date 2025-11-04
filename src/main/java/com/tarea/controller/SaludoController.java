package com.tarea.controller;

import com.tarea.util.MenuNavegacion;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/saludo")
public class SaludoController {

    @GetMapping
    public String manejador(
            @RequestParam("name") String name,
            @RequestParam("email") String email) {

        LocalTime now = LocalTime.now();
        String greeting;

        if (now.isBefore(LocalTime.of(12, 0))) {
            greeting = "Buenos días";
        } else if (now.isBefore(LocalTime.of(18, 0))) {
            greeting = "Buenas tardes";
        } else {
            greeting = "Buenas noches";
        }

        String format = now.format(DateTimeFormatter.ofPattern("HH:mm:ss"));

        return """
                <html>
                <head>
                <meta charset='UTF-8'>
                <title>Saludo</title>
                </head>
                <body style='font-family:Arial; text-align:center; margin-top:50px;'>
                    %s
                    <h1>%s, %s!</h1>
                    <p>Tu email es: %s</p>
                    <p>Hora local: %s</p>
                </body>
                </html>
                """.formatted(MenuNavegacion.getMenu(), greeting, name, email, format);
    }
}