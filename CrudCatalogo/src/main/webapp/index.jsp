<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Login - Digital Catalog</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body class="login-body">

<div class="login-container">
  <div class="login-card">
    <h1>Digital Catalog</h1>
    <p>Ingreso al sistema</p>

    <form action="LoginServlet" method="post">
      <label>Correo electrónico</label>
      <input type="email" name="email" placeholder="Ingrese su correo" required>

      <label>Contraseña</label>
      <input type="password" name="password" placeholder="Ingrese su contraseña" required>

      <button type="submit">Iniciar sesión</button>
    </form>

    <%
      String error = (String) request.getAttribute("error");
      if (error != null) {
    %>
    <div class="error"><%= error %></div>
    <%
      }
    %>
  </div>
</div>

</body>
</html>