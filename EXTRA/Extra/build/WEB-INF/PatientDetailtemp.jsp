<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%! private String html(String value) {
    if (value == null) return "";
    return value.replace("&", "&amp;").replace("\"", "&quot;")
                .replace("<", "&lt;").replace(">", "&gt;").replace("'", "&#39;");
} %>
<% java.util.List<?> listePatient = (java.util.List<?>) request.getAttribute("donnepatient"); %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Ouverture des détails patient</title>
</head>
<body>
<form id="transfertPatient" action="${pageContext.request.contextPath}/PatientDetail.php" method="post">
    <% if (listePatient != null) {
        for (int i = 0; i < listePatient.size(); i++) { %>
            <input type="hidden" name="donnepatient[<%= i %>]" value="<%= html(listePatient.get(i) == null ? "" : String.valueOf(listePatient.get(i))) %>">
    <%  }
       } %>
    <noscript><button type="submit">Afficher les détails</button></noscript>
</form>
<script>document.getElementById('transfertPatient').submit();</script>
</body>
</html>
