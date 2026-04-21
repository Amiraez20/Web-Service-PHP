<?php
interface IDao {
    function insert($item);
    function remove($item);
    function edit($item);
    function getAll();
    function getOne($ref);
}?>