<?php
class membre {
    private $_id, $_nom, $_prenom, $_loc, $_genre;

    function __construct($id, $n, $p, $l, $g) {
        $this->_id = $id;
        $this->_nom = $n;
        $this->_prenom = $p;
        $this->_loc = $l;
        $this->_genre = $g;
    }

    function fetchNom() { return $this->_nom; }
    function fetchPrenom() { return $this->_prenom; }
    function fetchVille() { return $this->_loc; }
    function fetchSexe() { return $this->_genre; }
}
?>