package org.unibl.etf.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.unibl.etf.model.Vlasnik;
import org.unibl.etf.repository.VlasnikRepository;

@Service
public class VlasnikService {

	@Autowired
    private VlasnikRepository repository;


    public List<Vlasnik> findAll() {
        return repository.findAll();
    }

    public Vlasnik findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public Vlasnik save(Vlasnik vlasnik) {
        return repository.save(vlasnik);
    }

    public Vlasnik update(Integer id, Vlasnik vlasnik) {
        Vlasnik existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setIme(vlasnik.getIme());
        existing.setPrezime(vlasnik.getPrezime());
        existing.setTelefon(vlasnik.getTelefon());

        return repository.save(existing);
    }
    
    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}