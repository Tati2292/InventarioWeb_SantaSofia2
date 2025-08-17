<%@page contentType="text/html; charset=UTF-8" %> 
<%  
  // Obtiene el contexto de la aplicación (ruta base) para construir URLs relativas.
  String ctx = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <!-- Configuración de codificación y vista adaptable a móviles -->
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    
    <!-- Título de la página que se muestra en la pestaña del navegador -->
    <title>Inicio - Santa Sofía</title>
    
    <!-- Enlace al archivo CSS de estilos, usando la ruta base de la app -->
    <link rel="stylesheet" href="<%=ctx%>/assets/css/styles.css"/>
</head>

<body class="home">
    <!-- Encabezado de la página -->
    <header class="header">
        <!-- Logo de la empresa, con ruta relativa y texto alternativo -->
        <img src="<%=ctx%>/assets/img/logo_santa_sofia.png" class="logo" alt="Logo"/>
    </header>

    <!-- Contenido principal -->
    <main class="container">
        <!-- Título principal centrado -->
        <h1 class="title">
            BIENVENIDOS AL SISTEMA DE GESTIÓN DE INVENTARIOS DE CIUDADELA SANTA SOFÍA
        </h1>

        <!-- Sección de botones de acción -->
        <div class="actions">
            <!-- Botón para ir a la página de inicio de sesión -->
            <a class="btn" href="<%=ctx%>/login">Iniciar sesión</a>
            <!-- Botón para ir a la página de registro, con estilo diferente -->
            <a class="btn outline" href="<%=ctx%>/register">Registrarse</a>
        </div>
    </main>
</body>
</html>
