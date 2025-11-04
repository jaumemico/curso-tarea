package com.tarea.controller;

import com.tarea.util.MenuNavegacion;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Controller
@RequestMapping("/tarea")
public class TareaFormController {

    @GetMapping
    @ResponseBody
    public String getFormPage() {
        return """
                <html>
                <head>
                <meta charset='UTF-8'>
                <title>Formulario</title>
                </head>
                <body style='font-family:Arial; text-align:center; margin-top:50px;'>
                    %s
                    <h1>Formulario de Tarea</h1>
                    <form action="/tarea/submit" method="post">
                        <label for="name">Nombre:</label><br>
                        <input type="text" id="name" name="name" required><br><br>
                        <label for="email">Email:</label><br>
                        <input type="email" id="email" name="email" required><br><br>
                        <button type="submit">Enviar</button>
                    </form>
                </body>
                </html>
                """.formatted(MenuNavegacion.getMenu());
    }

    @PostMapping("/submit")
    @ResponseBody
    public String manejador(
            @RequestParam("name") String name,
            @RequestParam("email") String email) {

        LocalTime now = LocalTime.now();
        String saludo;

        if (now.isBefore(LocalTime.of(12, 0))) {
            saludo = "Buenos días";
        } else if (now.isBefore(LocalTime.of(18, 0))) {
            saludo = "Buenas tardes";
        } else {
            saludo = "Buenas noches";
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
                """.formatted(MenuNavegacion.getMenu(), saludo, name, email, format);
    }
}