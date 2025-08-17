package com.santasofia.auth;

import com.santasofia.config.DB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

/**
 * Servlet encargado de manejar el inicio de sesión.
 * Atiende GET (mostrar formulario) y POST (procesar credenciales).
 */
@WebServlet(name="LoginServlet", urlPatterns={"/login"})
public class LoginServlet extends HttpServlet {

    /**
     * Muestra el formulario de login.
     * GET /login -> reenvía a login.jsp
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // forward: mantiene la misma request/response y NO cambia la URL en el navegador
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }

    /**
     * Procesa las credenciales enviadas por el formulario.
     * POST /login -> valida usuario y crea sesión, o muestra error.
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // 1) Captura de parámetros del formulario
        String correo = req.getParameter("correo");
        String contrasena = req.getParameter("contrasena");

        // 2) Consulta a BD usando try-with-resources para cerrar recursos automáticamente
        try (Connection cn = DB.get(); // obtiene conexión (Singleton) desde DB
             PreparedStatement ps = cn.prepareStatement(
                     // Nota: aquí se compara contraseña en texto plano.
                     // En producción deberías almacenar hash + salt y verificar con BCrypt/Argon2.
                     "SELECT id_usuario FROM usuarios WHERE correo=? AND contrasena=?"
             )) {

            // 3) Enlazar parámetros de forma segura (evita SQL Injection)
            ps.setString(1, correo);
            ps.setString(2, contrasena);

            // 4) Ejecutar consulta
            try (ResultSet rs = ps.executeQuery()) {

                // 5) Si existe el usuario, autenticación correcta
                if (rs.next()) {
                    // Crea/obtiene la sesión HTTP
                    HttpSession ses = req.getSession(true);
                    // Guarda dato mínimo de identidad (correo). Evita poner contraseñas en sesión.
                    ses.setAttribute("usuarioCorreo", correo);

                    // 6) Redirige al flujo de pedidos (controlador /pedidos con action=form)
                    // sendRedirect cambia la URL en el navegador y evita reenvío del formulario al refrescar.
                    resp.sendRedirect(req.getContextPath() + "/pedidos?action=form");

                } else {
                    // 7) Credenciales inválidas: devuelve al login con mensaje de error
                    req.setAttribute("error", "Correo o contraseña incorrectos.");
                    req.getRequestDispatcher("login.jsp").forward(req, resp);
                }
            }

        } catch (Exception e) {
            // 8) Error de conexión o SQL: muestra mensaje amigable
            req.setAttribute("error", "No fue posible conectar a la base de datos: " + e.getMessage());
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}
