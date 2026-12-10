<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% java.util.List<?> listePatient = (java.util.List<?>) request.getAttribute("donnepatient"); %>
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
    <% if (listePatient != null && !listePatient.isEmpty()) { %>
    <table>
        <tr><th>Âge</th><td><%= listePatient.size() > 0 ? listePatient.get(0) : "" %></td></tr>
        <tr><th>E-mail</th><td><%= listePatient.size() > 1 ? listePatient.get(1) : "" %></td></tr>
        <tr><th>Identifiant</th><td><%= listePatient.size() > 2 ? listePatient.get(2) : "" %></td></tr>
        <tr><th>Mot de passe</th><td><%= listePatient.size() > 3 ? listePatient.get(3) : "" %></td></tr>
        <tr><th>Nom</th><td><%= listePatient.size() > 4 ? listePatient.get(4) : "" %></td></tr>
        <tr><th>Prénom</th><td><%= listePatient.size() > 5 ? listePatient.get(5) : "" %></td></tr>
        <tr><th>Date de naissance</th><td><%= listePatient.size() > 6 ? listePatient.get(6) : "" %></td></tr>
    </table>
    <% } else { %>
    <p class="vide">Aucun patient trouvé.</p>
    <% } %>
    <a href="${pageContext.request.contextPath}/">Retour à l'accueil</a>
    <a href="${pageContext.request.contextPath}/consultation?IdPatient=${listePatient.size() > 2 ? listePatient.get(2) : ""}">Voir les Consultations de cette Patient</a>
    <a href="${pageContext.request.contextPath}/VersLoginMedecin?IdPatient=${listePatient.size() > 2 ? listePatient.get(2) : ""}">Créer une Consultation pour cette Patient</a>
</main>
</body>
</html>
