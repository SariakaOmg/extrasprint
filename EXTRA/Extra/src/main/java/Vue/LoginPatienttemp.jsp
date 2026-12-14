<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Connexion patient</title>
 </style>
</head>
<body>

<form id="formPhp" action="<%= request.getContextPath() %>/LoginPatient.php" method="POST">
    <input type="hidden" name="chemin" id="chemin" value="<%= request.getContextPath() %>/login">
    <noscript><button type="submit">Continuer</button></noscript>
</form>
<script>document.getElementById('formPhp').submit();</script>

</body>
</html>
