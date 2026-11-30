<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Détails du patient</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; min-height: 100vh; display: grid; place-items: center; padding: 24px; font-family: Arial, sans-serif; color: #183044; background: #f2f7f8; }
        main { width: min(100%, 620px); padding: 36px; background: #fff; border-radius: 16px; box-shadow: 0 12px 36px #17364a18; }
        h1 { margin: 0 0 24px; font-size: 1.8rem; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 13px; border-bottom: 1px solid #dce7ea; text-align: left; }
        th { width: 35%; color: #607483; }
        td { font-weight: 600; }
        .vide { margin: 0; padding: 18px; border-radius: 8px; color: #8a3b32; background: #fff0ed; }
        a { display: inline-block; margin-top: 22px; color: #127c70; text-decoration: none; font-weight: 700; }
    </style>
</head>
<body>
<main>
    <h1>Détails du patient</h1>
    <%
        ArrayList<Object> patient = (ArrayList<Object>) request.getAttribute("donnepatient");
        if (patient != null && patient.size() >= 7) {
    %>
    <table>
        <tr><th>Âge</th><td><%= patient.get(0) == null ? "" : patient.get(0) %></td></tr>
        <tr><th>E-mail</th><td><%= patient.get(1) == null ? "" : patient.get(1) %></td></tr>
        <tr><th>Identifiant</th><td><%= patient.get(2) == null ? "" : patient.get(2) %></td></tr>
        <tr><th>Mot de passe</th><td><%= patient.get(3) == null ? "" : patient.get(3) %></td></tr>
        <tr><th>Nom</th><td><%= patient.get(4) == null ? "" : patient.get(4) %></td></tr>
        <tr><th>Prénom</th><td><%= patient.get(5) == null ? "" : patient.get(5) %></td></tr>
        <tr><th>Date de naissance</th><td><%= patient.get(6) == null ? "" : patient.get(6) %></td></tr>
    </table>
    <%
        } else {
    %>
    <p class="vide">Aucun patient trouvé.</p>
    <%
        }
    %>
    <a href="${pageContext.request.contextPath}/">Retour à l'accueil</a>
</main>
</body>
</html>
