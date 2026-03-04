<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta http-equiv="refresh" content="0; url=<%= request.getContextPath() %>/reservations/">
    <title>Redirection...</title>
</head>
<body>
    <p>Redirection vers l'application...</p>
    <a href="<%= request.getContextPath() %>/reservations/">Cliquez ici si vous n'êtes pas redirigé</a>
</body>
</html>
