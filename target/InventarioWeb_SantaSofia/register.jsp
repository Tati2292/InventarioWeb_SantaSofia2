<%@page contentType="text/html; charset=UTF-8" %> 
<%  
  // Se obtiene el contexto de la aplicación (ruta base del proyecto)
  String ctx = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <!-- Configuración de codificación de caracteres y vista adaptable -->
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    
    <!-- Título que se muestra en la pestaña del navegador -->
    <title>Registrarse</title>
    
    <!-- Vincula el archivo de estilos CSS usando la ruta base del proyecto -->
    <link rel="stylesheet" href="<%=ctx%>/assets/css/styles.css"/>
</head>

<body>
    <!-- Encabezado de la página con el logo de la empresa -->
    <header class="header">
        <img src="<%=ctx%>/assets/img/logo_santa_sofia.png" class="logo" alt="Logo"/>
    </header>

    <!-- Contenedor principal del formulario -->
    <div class="form">
        <h2>Registrarse</h2>
        
        <!-- Formulario de registro que envía los datos al servlet /register -->
        <form method="post" action="<%=ctx%>/register">
            
            <!-- Campo de entrada para el correo -->
            <label>Correo</label>
            <input type="email" name="correo" placeholder="correo@ejemplo.com" required />
            
            <!-- Campo de entrada para la contraseña -->
            <label>Contraseña</label>
            <input type="password" name="contrasena" placeholder="••••••••" required />
            
            <!-- Botón para enviar el formulario -->
            <button class="btn" type="submit">Crear cuenta</button>
            
            <!-- Botón secundario para ir a la página de inicio de sesión -->
            <a class="btn outline" href="<%=ctx%>/login">Iniciar sesión</a>
        </form>

        <%  
          // Si el servlet envía un atributo "error" en la request,
          // se muestra el mensaje de error en pantalla.
          if (request.getAttribute("error") != null) { 
        %>
            <p class="alert"><%= request.getAttribute("error") %></p>
        <% } %>
    </div>
</body>
</html>
