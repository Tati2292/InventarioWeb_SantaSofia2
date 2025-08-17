<%@page contentType="text/html; charset=UTF-8" %>
<%@page import="java.util.*" %>
<%@page import="com.santasofia.model.Cliente,com.santasofia.model.Producto" %>
<%
  String ctx = request.getContextPath();
%>
<!DOCTYPE html><html lang="es"><head>
<meta charset="UTF-8"/><meta name="viewport" content="width=device-width, initial-scale=1"/>
<title>Hacer pedido</title>
<link rel="stylesheet" href="<%=ctx%>/assets/css/styles.css"/></head>
<body>
<header class="header">
  <img src="<%=ctx%>/assets/img/logo_santa_sofia.png" class="logo" alt="Logo"/>
  <nav class="nav">
    <a href="<%=ctx%>/pedidos?action=list&idCliente=1">Ver pedidos (cliente 1)</a>
    <a href="<%=ctx%>/logout">Cerrar sesión</a>
  </nav>
</header>

<div class="form">
  <h2>Hacer pedido</h2>
  <form method="post" action="<%=ctx%>/pedidos">
    <label>Cliente</label>
    <select name="idCliente" required>
      <%
        java.util.List<com.santasofia.model.Cliente> clientes=(java.util.List<com.santasofia.model.Cliente>)request.getAttribute("clientes");
        for(com.santasofia.model.Cliente c: clientes){
      %>
        <option value="<%= c.getIdCliente() %>"><%= c.getNombre() %></option>
      <% } %>
    </select>

    <label>Producto</label>
    <select name="idProducto" required>
      <%
        java.util.List<com.santasofia.model.Producto> productos=(java.util.List<com.santasofia.model.Producto>)request.getAttribute("productos");
        for(com.santasofia.model.Producto p: productos){
      %>
        <option value="<%= p.getIdProducto() %>"><%= p.getNombre() %></option>
      <% } %>
    </select>

    <label>Cantidad</label>
    <input type="number" name="cantidad" min="1" value="1" required />

    <button class="btn" type="submit">Guardar pedido</button>
  </form>
</div>
</body></html>
