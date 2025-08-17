package com.santasofia.web;

import com.santasofia.dao.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="PedidoController", urlPatterns={"/pedidos"})
public class PedidoController extends HttpServlet {

  private final ClienteDAO clienteDAO = new ClienteDAO();
  private final ProductoDAO productoDAO = new ProductoDAO();
  private final com.santasofia.dao.PedidoDAO pedidoDAO = new com.santasofia.dao.PedidoDAO();

  @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    HttpSession ses = req.getSession(false);
    if (ses == null || ses.getAttribute("usuarioCorreo") == null) { resp.sendRedirect(req.getContextPath()+"/login"); return; }

    String action = req.getParameter("action");
    if (action == null) action = "form";

    try {
      if ("list".equals(action)) {
        int idCliente = Integer.parseInt(req.getParameter("idCliente"));
        req.setAttribute("idCliente", idCliente);
        req.setAttribute("pedidos", pedidoDAO.listarPorCliente(idCliente));
        req.getRequestDispatcher("/WEB-INF/views/pedidos/list.jsp").forward(req, resp);
      } else if ("delete".equals(action)) {
        int id = Integer.parseInt(req.getParameter("id"));
        pedidoDAO.eliminar(id);
        int idCliente = Integer.parseInt(req.getParameter("idCliente"));
        resp.sendRedirect(req.getContextPath()+"/pedidos?action=list&idCliente="+idCliente);
      } else { // form
        req.setAttribute("clientes", clienteDAO.listar());
        req.setAttribute("productos", productoDAO.listar());
        req.getRequestDispatcher("/WEB-INF/views/pedidos/form.jsp").forward(req, resp);
      }
    } catch (Exception e) { throw new ServletException("Error en pedidos: "+e.getMessage(), e); }
  }

  @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    HttpSession ses = req.getSession(false);
    if (ses == null || ses.getAttribute("usuarioCorreo") == null) { resp.sendRedirect(req.getContextPath()+"/login"); return; }

    try {
      int idCliente = Integer.parseInt(req.getParameter("idCliente"));
      int idProducto = Integer.parseInt(req.getParameter("idProducto"));
      int cantidad  = Integer.parseInt(req.getParameter("cantidad"));
      int nuevoId   = pedidoDAO.crearConDetalle(idCliente, idProducto, cantidad);
      resp.sendRedirect(req.getContextPath()+"/pedidos?action=list&idCliente="+idCliente);
    } catch (Exception e) { throw new ServletException("No se pudo crear el pedido: "+e.getMessage(), e); }
  }
}
