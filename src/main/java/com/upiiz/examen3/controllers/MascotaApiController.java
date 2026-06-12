package com.upiiz.examen3.controllers;

import com.upiiz.examen3.entities.Mascota;
import com.upiiz.examen3.services.MascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
public class MascotaApiController {

    @Autowired
    private MascotaService service;

    @GetMapping
    public List<Mascota> getAll() {
        return service.obtenerTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mascota> getById(@PathVariable Long id) {
        return service.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Mascota create(@RequestBody Mascota mascota) {
        return service.guardar(mascota);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mascota> update(@PathVariable Long id, @RequestBody Mascota detalles) {
        return service.obtenerPorId(id).map(mascota -> {
            mascota.setNombre(detalles.getNombre());
            mascota.setEspecie(detalles.getEspecie());
            mascota.setRaza(detalles.getRaza());
            mascota.setEdad(detalles.getEdad());
            return ResponseEntity.ok(service.guardar(mascota));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if(service.obtenerPorId(id).isPresent()) {
            service.eliminar(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
