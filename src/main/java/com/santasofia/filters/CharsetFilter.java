package com.santasofia.filters;

import javax.servlet.*;
import java.io.IOException;

/**
 * Filtro que asegura que todas las peticiones y respuestas
 * usen codificación de caracteres UTF-8.
 * Esto es importante para que acentos, ñ y caracteres especiales
 * se manejen correctamente en toda la aplicación.
 */
public class CharsetFilter implements Filter {

    /**
     * Método de inicialización del filtro.
     * Aquí no se requiere lógica, pero el método debe estar definido.
     */
    public void init(FilterConfig f) {
        // Sin implementación (vacío porque no hay configuración inicial necesaria)
    }

    /**
     * Método principal del filtro.
     * Se ejecuta antes de que la solicitud llegue al servlet o JSP de destino.
     *
     * @param req   Objeto que representa la petición HTTP
     * @param res   Objeto que representa la respuesta HTTP
     * @param chain Cadena de filtros, para pasar la solicitud al siguiente filtro/servlet
     */
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        // Establece la codificación UTF-8 para la entrada (request)
        req.setCharacterEncoding("UTF-8");

        // Establece la codificación UTF-8 para la salida (response)
        res.setCharacterEncoding("UTF-8");

        // Continúa con el siguiente filtro o recurso destino
        chain.doFilter(req, res);
    }

    /**
     * Método que se ejecuta cuando el filtro se destruye.
     * No hay recursos que liberar en este caso.
     */
    public void destroy() {
        // Sin implementación
    }
}
