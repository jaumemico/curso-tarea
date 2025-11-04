package com.tarea.controller;

import com.tarea.util.MenuNavegacion;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Properties;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/sistema")
public class SistemaInfoController {

    @GetMapping
    public String obtenerPropiedadSistema() {
        StringBuilder respuesta = new StringBuilder();

        respuesta.append("<html>")
                .append("<head>")
                .append("<meta charset='UTF-8'>")
                .append("<title>Propiedades del Sistema</title>")
                .append("</head>")
                .append("<body style='font-family:Arial; text-align:center; margin-top:50px;'>")
                .append(MenuNavegacion.getMenu())
                .append("<h1>Propiedades del Sistema</h1>");

            // Obtener todas las propiedades
            Properties propiedades = System.getProperties();
            String todasPropiedades = propiedades.entrySet().stream()
                    .map(entry -> "<p><strong>" + entry.getKey() + ":</strong> " + entry.getValue() + "</p>")
                    .collect(Collectors.joining());
            respuesta.append(todasPropiedades);


        respuesta.append("</body>")
                .append("</html>");

        return respuesta.toString();
    }
}