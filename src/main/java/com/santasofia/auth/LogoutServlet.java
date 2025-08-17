package com.santasofia.auth;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * Servlet encargado de cerrar la sesión del usuario.
 * Atiende la URL /logout.
 */
@WebServlet(name="LogoutServlet", urlPatterns={"/logout"})
public class LogoutServlet extends HttpServlet {

    /**
     * Método GET para manejar la salida del usuario.
     * GET /logout -> invalida la sesión y redirige a /login.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Obtiene la sesión actual sin crear una nueva (false).
        HttpSession s = req.getSession(false);

        // Si existe una sesión activa, la invalida (borra todos los atributos).
        if (s != null) s.invalidate();

        // Redirige al formulario de inicio de sesión.
        // Se usa sendRedirect para cambiar la URL en el navegador.
        resp.sendRedirect(req.getContextPath() + "/login");
    }
}
