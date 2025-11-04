package com.tarea.controller;

    import com.tarea.util.MenuNavegacion;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RestController;

    import java.security.SecureRandom;

    @RestController
    @RequestMapping("/password")
    public class GeneradorPasswordController {

        private static final String MAYUS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        private static final String MINUS = "abcdefghijklmnopqrstuvwxyz";
        private static final String DIGITOS = "0123456789";
        private static final String CARACTERES = "!@#$%^&*()-_+=<>?";
        private static final String TODO = MAYUS + MINUS + DIGITOS + CARACTERES;

        private static final SecureRandom RANDOM = new SecureRandom();
        private static final int DEFAULT_LENGTH = 12;

        @GetMapping
        public String generaPassword() {
            String password = generaRandomPassword(DEFAULT_LENGTH);
            return """
                <html>
                <head>
                <meta charset='UTF-8'>
                <title>Generador de Contraseñas</title>
                </head>
                <body style='font-family:Arial; text-align:center; margin-top:50px;'>
                    %s
                    <h1>Generador de Contraseñas</h1>
                    <p>Tu contraseña aleatoria es:</p>
                    <h2>%s</h2>
                </body>
                </html>
                """.formatted(MenuNavegacion.getMenu(), password);
        }

        private String generaRandomPassword(int length) {
            StringBuilder password = new StringBuilder(length);

            password.append(MAYUS.charAt(RANDOM.nextInt(MAYUS.length())));
            password.append(MINUS.charAt(RANDOM.nextInt(MINUS.length())));
            password.append(DIGITOS.charAt(RANDOM.nextInt(DIGITOS.length())));
            password.append(CARACTERES.charAt(RANDOM.nextInt(CARACTERES.length())));

            for (int i = 4; i < length; i++) {
                password.append(TODO.charAt(RANDOM.nextInt(TODO.length())));
            }

            return mezclaString(password.toString());
        }

        private String mezclaString(String input) {
            char[] characters = input.toCharArray();
            for (int i = characters.length - 1; i > 0; i--) {
                int j = RANDOM.nextInt(i + 1);
                char temp = characters[i];
                characters[i] = characters[j];
                characters[j] = temp;
            }
            return new String(characters);
        }
    }