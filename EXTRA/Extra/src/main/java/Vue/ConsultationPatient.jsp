<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% java.util.List<?> listeConsultation = (java.util.List<?>) request.getAttribute("donneconsultation"); %>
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
    <h1>Tous les consultations :</h1>
    <% if (listeConsultation != null && !listeConsultation.isEmpty()) { %>
        <table>
            <thead>
                <tr>
                    <th>Date de consultation</th>
                    <th>Médecin</th>
                    <th>Patient</th>
                    <th>Etablissement</th>
                </tr>
            </thead>
            <tbody>
                <% for (Object consultation : listeConsultation) { %>
                <tr onclick="window.location='${pageContext.request.contextPath}/consultationDetail?IdConsultation=<%= ((java.util.List<?>) consultation).get(0) %>'" style="cursor:pointer;">
                    <td><%= ((java.util.List<?>) consultation).get(13) %></td>
                    <td><%= ((java.util.List<?>) consultation).get(9) %></td>
                    <td><%= ((java.util.List<?>) consultation).get(2) %></td>
                    <td><%= ((java.util.List<?>) consultation).get(11) %></td>
                </tr>
                <% } %>
            </tbody>
        </table>
    <% } else { %>
        <p class="vide">Aucune consultation trouvée.</p>
    <% } %>
</main>
</body>
</html>