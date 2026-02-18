package es.fplumara.dam1.prestamos.service;

import es.fplumara.dam1.prestamos.model.Material;

import java.util.List;

public interface MaterialService {

    public void registrarMaterial(Material material);

    public void darDeBaja(String idMaterial);

    public List<Material> listar();
}