package com.santasofia.config;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Clase utilitaria para obtener conexiones a la base de datos MySQL.
 * Encapsula los datos de conexión y la carga del driver.
 */
public class DB {

    // Bloque estático: se ejecuta una sola vez al cargar la clase
    static {
        try {
            // Carga explícita del driver MySQL (opcional en JDBC moderno, pero útil para robustez)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // Si el driver no está en el classpath, lanza excepción y detiene la app
            throw new RuntimeException("Driver MySQL no encontrado en el classpath", e);
        }
    }

    // URL de conexión: formato jdbc:mysql://host:puerto/basedatos
    // Nota: useSSL=false desactiva SSL, serverTimezone evita errores de zona horaria,
    // allowPublicKeyRetrieval=true permite autenticación con MySQL 8+
    private static final String URL =
        "jdbc:mysql://localhost:3306/Santa_Sofia?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    // Credenciales de acceso a MySQL
    private static final String USER = "root";
    private static final String PASS = "1140854363";

    /**
     * Obtiene una nueva conexión a la base de datos.
     * Cada llamada devuelve un Connection fresco (no usa Singleton).
     *
     * @return objeto Connection listo para usar
     * @throws Exception si falla la conexión
     */
    public static Connection get() throws Exception {
        // DriverManager obtiene la conexión usando los parámetros definidos arriba
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
