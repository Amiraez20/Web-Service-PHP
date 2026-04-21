<?php
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    include_once '../service/mmbr_services.php';
    $lastName = $_POST['txt_nom'] ?? '';
    $firstName = $_POST['txt_prenom'] ?? '';
    $city = $_POST['txt_ville'] ?? '';
    $gender = $_POST['txt_sexe'] ?? '';

    $handler = new EtudiantService();
    $handler->insert(new membre(0, $lastName, $firstName, $city, $gender));

    header('Content-Type: application/json');
    echo json_encode($handler->fetchAllData());
}
?>