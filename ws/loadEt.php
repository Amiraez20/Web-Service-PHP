<?php
include_once '../service/mmbr_services.php';
$handler = new EtudiantService();
header('Content-Type: application/json');
echo json_encode($handler->fetchAllData());
?>