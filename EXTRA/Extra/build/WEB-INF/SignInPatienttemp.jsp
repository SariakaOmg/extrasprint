<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Ouverture de l'inscription</title>
</head>
<body>
<form id="formPhp" action="${pageContext.request.contextPath}/SignInPatient.php" method="post">
    <input type="hidden" name="chemin" value="${pageContext.request.contextPath}/inscription">
    <noscript><button type="submit">Continuer</button></noscript>
</form>
<script>document.getElementById('formPhp').submit();</script>
</body>
</html>
