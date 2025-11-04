package com.tarea.util;

public class MenuNavegacion {

    public static String getMenu() {
        return """
                <nav>
                    <ul style='list-style:none; padding:0;'>
                        <li style='margin:10px;'><a href="/home">Home</a></li>
                        <li style='margin:10px;'><a href="/tarea">Principal</a></li>
                        <li style='margin:10px;'><a href="/password">Genera Password</a></li>
                        <li style='margin:10px;'><a href="/sistema">Sistema</a></li>
                        <li style='margin:10px;'><a href="/noexiste">Error</a></li>
                    </ul>
                </nav>
                """;
    }
}
