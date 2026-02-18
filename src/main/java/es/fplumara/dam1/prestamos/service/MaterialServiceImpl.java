package es.fplumara.dam1.prestamos.service;

import es.fplumara.dam1.prestamos.exception.DuplicadoException;
import es.fplumara.dam1.prestamos.model.Material;
import es.fplumara.dam1.prestamos.repository.Repository;

import java.util.List;
import java.util.Optional;

public class MaterialServiceImpl implements MaterialService {
    Repository<Material> materialRepository;

    public MaterialServiceImpl() {
        super();
    }

    @Override
    public List<Material> listar() {
        return List.of();
    }

    @Override
    public void darDeBaja(String idMaterial) {
        if (idMaterial)

    }

    @Override
    public void registrarMaterial(Material material) {
        Optional<Material> materialOptional = materialRepository.findById(material.getId());
        if (materialOptional != null){
            throw new DuplicadoException("El material ya existe");

        }

        if (material.getId() == null || material.getId().isBlank()){
            throw new IllegalArgumentException("El id es blanco");
        }

    }
}

