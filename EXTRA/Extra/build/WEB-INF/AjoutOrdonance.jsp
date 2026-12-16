<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% java.util.List<?> IdConsultation = (java.util.List<?>) request.getAttribute("IdConsultation"); 
 java.util.List<?> MedicamentList = (java.util.List<?>) request.getAttribute("MedicamentList");
%>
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
<form action="<%= request.getContextPath() %>/AjouterOrdonnance" method="post">
<h1>Formulaire Ajout Ordonance</h1>
<input type="hidden" name="IdConsultation_consultation_medicamentposologie" value="<%= IdConsultation.get(0) %>">
<label for="medicament"> Medicament : </label>
<select id="medicament" name="IdMedicament_medicament_medicamentposologie" required>
  <option value="">-- Sélectionnez --</option>
  <% for (Object medicament : MedicamentList) { %>
    <option value="<%= ((java.util.List<?>) medicament).get(0) %>"><%= ((java.util.List<?>) medicament).get(1) %></option>
  <% } %>
</select>
Duree de Consommation (En jour) : <input type="text" name="durreeConsom_medicamentposologie" min="1" required>
Maraina : <input type="text" name="Maraina_medicamentposologie" value="1">
Atoandro : <input type="text" name="Atoandro_medicamentposologie" value="1">
Hariva : <input type="text" name="Hariva_medicamentposologie" value="1">
<input type="submit" value="Ajouter">
<a href="<%= request.getContextPath() %>/consultationDetail?IdConsultation=<%= IdConsultation.size() > 0 ? IdConsultation.get(0) : "" %>">Retour</a>
</form>
</main>
</body>
</html>