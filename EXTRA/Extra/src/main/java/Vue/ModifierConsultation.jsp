<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% java.util.List<?> c = (java.util.List<?>) request.getAttribute("ConsultationModif"); %>
<!DOCTYPE html>
<html lang="fr">
<head><meta charset="UTF-8"><title>Modifier la consultation</title></head>
<body>
<% if (c != null && !c.isEmpty()) { %>
<form action="<%= request.getContextPath() %>/ModifierConsultation" method="post">
    <h1>Modifier la consultation <%= c.get(0) %></h1>
    <input type="hidden" name="IdConsultation_consultation" value="<%= c.get(0) %>">
    Date : <input type="date" name="DateConsultation_consultation" value="<%= c.get(1) %>" required><br>
    Tension : <input type="text" name="Tension_p_consultation" value="<%= c.get(2) %>" required><br>
    Temperature : <input type="text" name="Temperature_p_consultation" value="<%= c.get(3) %>" required><br>
    Pousse : <input type="text" name="Pousse_p_consultation" value="<%= c.get(4) %>" required><br>
    <button type="submit">Enregistrer</button>
</form>
<a href="<%= request.getContextPath() %>/consultationDetail?IdConsultation=<%= c.get(0) %>">Annuler</a>
<% } else { %>
<p>Consultation introuvable.</p>
<% } %>
</body>
</html>