package es.fplumara.dam1.prestamos.repository;

import es.fplumara.dam1.prestamos.model.Identificable;

import java.util.*;

public class BaseRepository <T extends Identificable> implements Repository<T> {

    Map<String, T> datos;


    @Override
    public void delete(String id) {

    }

    @Override
    public List listAll() {
        return List.of();
    }

    @Override
    public Optional findById(String id) {
        return Optional.empty();
    }

    @Override
    public void save(Identificable elemento) {


    }
}
