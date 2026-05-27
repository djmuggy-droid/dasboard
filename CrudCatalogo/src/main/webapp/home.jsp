<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String usuario = (String) session.getAttribute("user");
    String rol = (String) session.getAttribute("rol");
    String email = (String) session.getAttribute("email");

    if (usuario == null) {
        response.sendRedirect("index.jsp");
        return;
    }
%>

<html>
<head>
    <title>Dashboard - Digital Catalog</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body class="dashboard-body">

<div class="sidebar">
    <h2>Digital Catalog</h2>
    <a href="#">Inicio</a>
    <a href="#">Perfil</a>
    <a href="#">Productos</a>
    <a href="#">Reportes</a>
    <a href="LogoutServlet">Cerrar sesión</a>
</div>

<div class="main-content">

    <div class="topbar">
        <h1>Dashboard Personal</h1>
        <span>Bienvenido/a, <%= usuario %></span>
    </div>

    <div class="profile-card">
        <img src="img/perfil.png" alt="Foto de perfil">

        <div>
            <h2><%= usuario %></h2>
            <p><strong>Correo:</strong> <%= email %></p>
            <p><strong>Rol:</strong> <%= rol %></p>
            <p><strong>Proyecto:</strong> Sistema Web con JSP, Servlets y SQL Server</p>
        </div>
    </div>

    <div class="cards-container">

        <div class="card">
            <img src="img/productos.png" alt="Productos">
            <h3>Productos</h3>
            <p>Gestión visual de productos dentro del catálogo digital.</p>
        </div>

        <div class="card">
            <img src="img/usuarios.png" alt="Usuarios">
            <h3>Usuarios</h3>
            <p>Administración de usuarios registrados en el sistema.</p>
        </div>

        <div class="card">
            <img src="img/reportes.png" alt="Reportes">
            <h3>Reportes</h3>
            <p>Resumen de información para mejorar la toma de decisiones.</p>
        </div>

    </div>

    <div class="info-section">
        <h2>Información personal</h2>
        <p>
            Este dashboard fue diseñado como una mejora visual del HOME.jsp, aplicando principios básicos de UX/UI,
            organización de contenidos, uso de imágenes, estilos CSS y una estructura clara para el usuario final.
        </p>
    </div>

</div>

</body>
</html>