<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% java.util.List<?> listePatient = (java.util.List<?>) request.getAttribute("IdPatient"); %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <form action="${pageContext.request.contextPath}/LoginMedecin" method="post">
    <h1>Formulaire Connexion Medecin</h1>
    <input type="hidden" name="IdPatient" value="<%= listePatient.size() > 0 ? listePatient.get(0) : "" %>">
    Nom : <input type="text" name="Nom_medecin" required><br>
    Mot de passe : <input type="password" name="MotDePasse_medecin" required><br>
    Email : <input type="email" name="Email_medecin" required><br>
    <button type="submit">Se connecter</button>
    </form>
</body>
</html>