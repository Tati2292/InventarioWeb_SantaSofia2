package com.santasofia.auth;

import com.santasofia.config.DB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

/**
 * Servlet encargado de registrar nuevos usuarios.
 * Atiende las rutas GET (mostrar formulario) y POST (procesar registro).
 */
@WebServlet(name="RegisterServlet", urlPatterns={"/register"})
public class RegisterServlet extends HttpServlet {

    /**
     * Muestra el formulario de registro.
     * GET /register -> redirige a register.jsp
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // forward mantiene la request actual, permitiendo mostrar mensajes si los hubiera
        req.getRequestDispatcher("register.jsp").forward(req, resp);
    }

    /**
     * Procesa el formulario de registro.
     * POST /register -> inserta nuevo usuario y crea sesión, o muestra error.
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 1) Captura de datos enviados desde el formulario
        String correo = req.getParameter("correo");
        String contrasena = req.getParameter("contrasena");

        // 2) Intento de insertar el nuevo usuario en la BD
        try (Connection cn = DB.get(); // obtiene conexión a la base de datos
             PreparedStatement ps = cn.prepareStatement(
                     "INSERT INTO usuarios(correo, contrasena) VALUES(?,?)")) {

            // Se configuran los parámetros de la consulta preparada
            ps.setString(1, correo);
            ps.setString(2, contrasena); 
            // ⚠ En producción, aquí se debería guardar un hash de la contraseña (BCrypt, Argon2, etc.)

            // Ejecuta la inserción
            ps.executeUpdate();

            // 3) Si la inserción es exitosa, se crea sesión para el nuevo usuario
            HttpSession ses = req.getSession(true);
            ses.setAttribute("usuarioCorreo", correo);

            // 4) Redirige al formulario de pedidos
            resp.sendRedirect(req.getContextPath() + "/pedidos?action=form");

        } catch (SQLException ex) {
            // Error SQL, por ejemplo, correo duplicado (clave única)
            req.setAttribute("error", "No fue posible registrar. ¿Correo ya existe?");
            req.getRequestDispatcher("register.jsp").forward(req, resp);

        } catch (Exception e) {
            // Error genérico inesperado
            req.setAttribute("error", "Error inesperado: " + e.getMessage());
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }
}
