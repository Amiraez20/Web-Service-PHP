<?php
include_once '../classes/etudiants.php';
include_once '../connexion/Conx.php';
include_once '../dao/IDaodb.php';

class EtudiantService implements IDao {
    private $db_link;

    function __construct() { 
        $instance = new Connexion(); 
        $this->db_link = $instance->accessDatabase();
    }

    public function insert($obj) {
        $sql = "INSERT INTO membre (last_name, first_name, residence, genre) 
                VALUES (:n, :p, :v, :s)";
        $stmt = $this->db_link->prepare($sql);
        $stmt->execute([
            ':n' => $obj->fetchNom(),
            ':p' => $obj->fetchPrenom(),
            ':v' => $obj->fetchVille(),
            ':s' => $obj->fetchSexe()
        ]);
    }

    public function fetchAllData() {
        $data = $this->db_link->query("SELECT * FROM membre");
        return $data->fetchAll(PDO::FETCH_ASSOC);
    }

    public function remove($o) {}
    public function edit($o) {}
    public function getAll() { return $this->fetchAllData(); }
    public function getOne($r) {}
}?>