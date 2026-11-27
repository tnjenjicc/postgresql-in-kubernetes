package org.unibl.etf.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.unibl.etf.model.Veterinar;
import org.unibl.etf.service.VeterinarService;

@RestController
@RequestMapping("/api/veterinari")
public class VeterinarController {
	
	@Autowired
    private VeterinarService service;


    @GetMapping
    public ResponseEntity<List<Veterinar>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Veterinar> findById(@PathVariable Integer id) {
        Veterinar veterinar = service.findById(id);

        if (veterinar == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(veterinar);
    }

    @PostMapping
    public ResponseEntity<Veterinar> save(@RequestBody Veterinar veterinar) {
        Veterinar saved = service.save(veterinar);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Veterinar> update(@PathVariable Integer id, @RequestBody Veterinar veterinar) {
        Veterinar updated = service.update(id, veterinar);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        if (service.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        service.deleteById(id);

        return ResponseEntity.ok("Veterinar je uspjesno obrisan.");
    }
}