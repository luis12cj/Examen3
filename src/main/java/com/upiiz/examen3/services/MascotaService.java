package com.upiiz.examen3.services;

import com.upiiz.examen3.entities.Mascota;
import com.upiiz.examen3.repositories.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MascotaService {

    @Autowired
    private MascotaRepository repository;

    public List<Mascota> obtenerTodas() {
        return repository.findAll();
    }

    public Optional<Mascota> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Mascota guardar(Mascota mascota) {
        return repository.save(mascota);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
