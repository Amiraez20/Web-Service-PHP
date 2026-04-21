<?php
class Connexion {
    private $pdo_engine;

    public function __construct() {
        $h = "localhost";
        $db = "gestion_academique";
        $u = "root";
        $p = "";
        try {
            $this->pdo_engine = new PDO("mysql:host=$h;dbname=$db;charset=utf8", $u, $p);
            $this->pdo_engine->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
        } catch (PDOException $ex) {
            die('Liaison interrompue : ' . $ex->getMessage());
        }
    }

    public function accessDatabase() {
        return $this->pdo_engine;
    }
}
?>