<%@page contentType="text/html; charset=UTF-8" %>
<%@page import="java.util.*" %>
<%@page import="com.santasofia.model.Pedido" %>
<%
  String ctx = request.getContextPath();
%>
<!DOCTYPE html><html lang="es"><head>
<meta charset="UTF-8"/><meta name="viewport" content="width=device-width, initial-scale=1"/>
<title>Pedidos del cliente</title>
<link rel="stylesheet" href="<%=ctx%>/assets/css/styles.css"/></head>
<body>
<header class="header">
  <img src="<%=ctx%>/assets/img/logo_santa_sofia.png" class="logo" alt="Logo"/>
  <nav class="nav">
    <a href="<%=ctx%>/pedidos?action=form">Nuevo pedido</a>
    <a href="<%=ctx%>/logout">Cerrar sesión</a>
  </nav>
</header>
<main class="container">
  <h2>Pedidos del cliente</h2>
  <table class="table">
    <tr><th>ID</th><th>Fecha</th><th>Estado</th><th>Total</th><th>Acciones</th></tr>
    <%
      java.util.List<com.santasofia.model.Pedido> pedidos=(java.util.List<com.santasofia.model.Pedido>)request.getAttribute("pedidos");
      if(pedidos!=null) for(com.santasofia.model.Pedido p: pedidos){
    %>
      <tr>
        <td><%= p.getIdPedido() %></td>
        <td><%= p.getFecha() %></td>
        <td><span class="badge"><%= p.getEstado() %></span></td>
        <td>$ <%= String.format("%.2f", p.getTotal()) %></td>
        <td><a href="<%=ctx%>/pedidos?action=delete&id=<%= p.getIdPedido() %>&idCliente=<%= p.getIdCliente() %>">Eliminar</a></td>
      </tr>
    <% } %>
  </table>
</main>
</body></html>
