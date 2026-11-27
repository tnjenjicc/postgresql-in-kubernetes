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

import org.unibl.etf.model.Terapija;
import org.unibl.etf.service.TerapijaService;

@RestController
@RequestMapping("/api/terapije")
public class TerapijaController {

	@Autowired
    private TerapijaService service;


    @GetMapping
    public ResponseEntity<List<Terapija>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Terapija> findById(@PathVariable Integer id) {
        Terapija terapija = service.findById(id);

        if (terapija == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(terapija);
    }

    @PostMapping
    public ResponseEntity<Terapija> save(@RequestBody Terapija terapija) {
        Terapija saved = service.save(terapija);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Terapija> update(@PathVariable Integer id, @RequestBody Terapija terapija) {
        Terapija updated = service.update(id, terapija);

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

        return ResponseEntity.ok("Terapija je uspjesno obrisana.");
    }
}