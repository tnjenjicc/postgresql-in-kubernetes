package org.unibl.etf.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.unibl.etf.model.Pregled;
import org.unibl.etf.repository.PregledRepository;

@Service
public class PregledService {

	@Autowired
    private PregledRepository repository;

    public List<Pregled> findAll() {
        return repository.findAll();
    }

    public Pregled findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public Pregled save(Pregled pregled) {
        return repository.save(pregled);
    }
    
    public Pregled update(Integer id, Pregled pregled) {
        Pregled existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setDatum(pregled.getDatum());
        existing.setOpis(pregled.getOpis());
        existing.setLjubimac(pregled.getLjubimac());
        existing.setVeterinar(pregled.getVeterinar());

        return repository.save(existing);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}