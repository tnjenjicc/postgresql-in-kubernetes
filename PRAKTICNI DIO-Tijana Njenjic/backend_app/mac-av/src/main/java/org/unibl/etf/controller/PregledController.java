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

import org.unibl.etf.model.Pregled;
import org.unibl.etf.service.PregledService;

@RestController
@RequestMapping("/api/pregledi")
public class PregledController {

	@Autowired
    private PregledService service;


    @GetMapping
    public ResponseEntity<List<Pregled>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pregled> findById(@PathVariable Integer id) {
        Pregled pregled = service.findById(id);

        if (pregled == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pregled);
    }

    @PostMapping
    public ResponseEntity<Pregled> save(@RequestBody Pregled pregled) {
        Pregled saved = service.save(pregled);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pregled> update(@PathVariable Integer id, @RequestBody Pregled pregled) {
        Pregled updated = service.update(id, pregled);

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

        return ResponseEntity.ok("Pregled je uspjesno obrisan.");
    }
}