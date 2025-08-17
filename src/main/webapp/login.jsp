<%@page contentType="text/html; charset=UTF-8" %> 
<%  
  // Obtiene el contexto de la aplicación (ruta base) para generar URLs absolutas relativas al proyecto.
  String ctx = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <!-- Configuración de codificación de caracteres y diseño adaptable -->
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    
    <!-- Título que se muestra en la pestaña del navegador -->
    <title>Iniciar sesión</title>
    
    <!-- Enlace al archivo de estilos CSS usando la ruta dinámica del proyecto -->
    <link rel="stylesheet" href="<%=ctx%>/assets/css/styles.css"/>
</head>

<body>
    <!-- Encabezado con el logo de la empresa -->
    <header class="header">
        <img src="<%=ctx%>/assets/img/logo_santa_sofia.png" class="logo" alt="Logo"/>
    </header>

    <!-- Contenedor del formulario de inicio de sesión -->
    <div class="form">
        <h2>Iniciar sesión</h2>
        
        <!-- Formulario que envía los datos por método POST al servlet /login -->
        <form method="post" action="<%=ctx%>/login">
            
            <!-- Campo para ingresar el correo -->
            <label>Correo</label>
            <input type="email" name="correo" placeholder="correo@ejemplo.com" required />
            
            <!-- Campo para ingresar la contraseña -->
            <label>Contraseña</label>
            <input type="password" name="contrasena" placeholder="••••••••" required />
            
            <!-- Botón para enviar el formulario -->
            <button class="btn" type="submit">Entrar</button>
            
            <!-- Botón secundario para ir al registro de usuario -->
            <a class="btn outline" href="<%=ctx%>/register">Registrarse</a>
        </form>

        <%  
          // Si existe un atributo "error" en la request (enviado por el servlet),
          // se muestra un mensaje de alerta con el contenido del error.
          if (request.getAttribute("error") != null) { 
        %>
            <p class="alert"><%= request.getAttribute("error") %></p>
        <% } %>
    </div>
</body>
</html>
