<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% java.util.List<?> listePatient = (java.util.List<?>) request.getAttribute("IdPatientEtIdMedecin"); %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <form action="${pageContext.request.contextPath}/CreateConsultation" method="post">
    <h1>Create Consultation</h1>
    <input type="hidden" name="IdPatient_patient_consultation" value="<%= listePatient.size() > 0 ? listePatient.get(0) : "" %>">
    <%-- <input type="hidden" name="IdMedecin_medecin_consultation" value="<%= listePatient.size() > 1 ? listePatient.get(1) : "" %>"> --%>
    Date Consultation : <input type="date" name="DateConsultation_consultation" required><br>

    Les Parametres du Patient :
    Tension : <input type="text" name="Tension_p_consultation" required><br>
    Temperature : <input type="text" name="Temperature_p_consultation" required><br>
    Pousse : <input type="text" name="Pousse_p_consultation" required><br>
    <button type="submit">Créer Consultation</button>
    </form>
</body>
</html>