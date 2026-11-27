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

import org.unibl.etf.model.Ljubimac;
import org.unibl.etf.service.LjubimacService;

@RestController
@RequestMapping("/api/ljubimci")
public class LjubimacController {

	@Autowired
    private LjubimacService service;

    @GetMapping
    public ResponseEntity<List<Ljubimac>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ljubimac> findById(@PathVariable Integer id) {
        Ljubimac ljubimac = service.findById(id);

        if (ljubimac == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ljubimac);
    }

    @PostMapping
    public ResponseEntity<Ljubimac> save(@RequestBody Ljubimac ljubimac) {
        Ljubimac saved = service.save(ljubimac);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ljubimac> update(@PathVariable Integer id, @RequestBody Ljubimac ljubimac) {
        Ljubimac updated = service.update(id, ljubimac);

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

        return ResponseEntity.ok("Ljubimac je uspjesno obrisan.");
    }
}