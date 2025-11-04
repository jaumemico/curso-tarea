package com.tarea.controller;

import com.tarea.util.MenuNavegacion;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
public class ErrorController {

    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound() {
        return """
                <html>
                <head>
                <meta charset='UTF-8'>
                <title>Error 404</title>
                </head>
                <body style='font-family:Arial; text-align:center; margin-top:50px;'>
                    %s
                    <h1>Error 404</h1>
                    <p>La página que buscas no existe.</p>
                </body>
                </html>
                """.formatted(MenuNavegacion.getMenu());
    }
}