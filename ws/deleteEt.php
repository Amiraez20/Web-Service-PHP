<?php
include_once '../service/mmbr_services.php';

$id = $_GET['id'] ?? null;

if ($id && is_numeric($id)) {
    $handler = new EtudiantService();
    $pdo = (new Connexion())->accessDatabase();
    $stmt = $pdo->prepare("DELETE FROM membre WHERE id = :id");
    $stmt->execute([':id' => (int)$id]);
    header('Content-Type: application/json');
    echo json_encode(['status' => 'deleted', 'id' => $id]);
} else {
    http_response_code(400);
    echo json_encode(['error' => 'ID invalide']);
}
?>