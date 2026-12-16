<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% java.util.List<?> listeOrdonance = (java.util.List<?>) request.getAttribute("medicamentPosologieList"); %>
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
<% if (listeOrdonance != null && !listeOrdonance.isEmpty()) { %>

  <h1>CONSULTATION DE <%= listeOrdonance.get(2) %> <%= listeOrdonance.get(3) %> Le <%= listeOrdonance.get(1) %></h1>
    <h2>Parametre : </h2>
        <h3>Tension :<%= listeOrdonance.get(6) %></h3>
        <h3>Temperature :<%= listeOrdonance.get(5) %></h3>
        <h3>Pousse :<%= listeOrdonance.get(4) %></h3>
        <% if (listeOrdonance.size() > 12) { %>
        <% for (int i = 12; i < listeOrdonance.size(); i++) { %>
            <% java.util.List<?> med = (java.util.List<?>) listeOrdonance.get(i); %>
            <h3>Medicament : <%= med.get(1) %></h3>
            <h3>Durée consommation : <%= med.get(3) %></h3>
            <h3>Maraina : <%= med.get(4) %></h3>
            <h3>Hariva : <%= med.get(5) %></h3>
            <h3>Atoandro : <%= med.get(6) %></h3>
        <% } %>
        <% } else { %>
            <h3>Aucun medicament prescrit pour cette consultation.</h3>
        <% } %>
   <h2>Par le medecin <%= listeOrdonance.get(7) %> Dans l'etablissement <%= listeOrdonance.get(8) %> , <%= listeOrdonance.get(9) %></h2>
   <% if (listeOrdonance.get(11).equals("Oui")) { %>
    <a href="<%= request.getContextPath() %>/VersModifierOrdonnance?IdConsultation=<%= listeOrdonance.get(0) %>">Ajouter cette ordonnance</a>
    <a href="<%= request.getContextPath() %>/VersModifierConsultation?IdConsultation=<%= listeOrdonance.get(0) %>">Modifier cette Consultation</a>
    <form action="<%= request.getContextPath() %>/SupprimerConsultation" method="post"
      onsubmit="return confirm('Supprimer cette consultation et son ordonnance ?');">
    <input type="hidden" name="IdConsultation" value="<%= listeOrdonance.get(0) %>">
    <button type="submit">Supprimer cette Consultation</button>
    </form>
    <% } else { %>
    <h3>Vous n'etes pas le medecin qui a fait cette consultation, vous ne pouvez pas modifier cette ordonnance.</h3>
    <% } %>
<% } else { %>
    <p class="vide">Aucun ordonnance trouvé.</p>
<% } %>
</main>
</body>
</html>