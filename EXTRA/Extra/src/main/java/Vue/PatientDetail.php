<?php
header('Content-Type: text/html; charset=UTF-8');
$List = $_POST['donnepatient'] ?? [];
if (!is_array($List)) {
    $List = [];
}
$valeur = static function (int $index) use ($List): string {
    return htmlspecialchars((string) ($List[$index] ?? ''), ENT_QUOTES | ENT_SUBSTITUTE, 'UTF-8');
};
?>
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
    <?php if (!empty($List)) { ?>
    <table>
        <tr><th>Âge</th><td><?= $valeur(0) ?></td></tr>
        <tr><th>E-mail</th><td><?= $valeur(1) ?></td></tr>
        <tr><th>Identifiant</th><td><?= $valeur(2) ?></td></tr>
        <tr><th>Mot de passe</th><td><?= $valeur(3) ?></td></tr>
        <tr><th>Nom</th><td><?= $valeur(4) ?></td></tr>
        <tr><th>Prénom</th><td><?= $valeur(5) ?></td></tr>
        <tr><th>Date de naissance</th><td><?= $valeur(6) ?></td></tr>
    </table>
    <?php
        } else {
    ?>
    <p class="vide">Aucun patient trouvé.</p>
    <?php
        }
    ?>
    <a href="/Extra/">Retour à l'accueil</a>
</main>
</body>
</html>
