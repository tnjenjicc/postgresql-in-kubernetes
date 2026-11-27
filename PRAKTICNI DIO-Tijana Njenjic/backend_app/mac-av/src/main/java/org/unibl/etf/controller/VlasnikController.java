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

import org.unibl.etf.model.Vlasnik;
import org.unibl.etf.service.VlasnikService;

@RestController
@RequestMapping("/api/vlasnici")
public class VlasnikController {

	@Autowired
    private VlasnikService service;

    @GetMapping
    public ResponseEntity<List<Vlasnik>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vlasnik> findById(@PathVariable Integer id) {
        Vlasnik vlasnik = service.findById(id);

        if (vlasnik == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(vlasnik);
    }

    @PostMapping
    public ResponseEntity<Vlasnik> save(@RequestBody Vlasnik vlasnik) {
        Vlasnik saved = service.save(vlasnik);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vlasnik> update(@PathVariable Integer id, @RequestBody Vlasnik vlasnik) {
        Vlasnik updated = service.update(id, vlasnik);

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

        return ResponseEntity.ok("Vlasnik je uspjesno obrisan.");
    }
}