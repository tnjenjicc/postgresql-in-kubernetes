package org.unibl.etf.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.unibl.etf.model.Veterinar;
import org.unibl.etf.repository.VeterinarRepository;

@Service
public class VeterinarService {

	@Autowired
    private VeterinarRepository repository;

    public List<Veterinar> findAll() {
        return repository.findAll();
    }

    public Veterinar findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public Veterinar save(Veterinar veterinar) {
        return repository.save(veterinar);
    }
    
    public Veterinar update(Integer id, Veterinar veterinar) {
        Veterinar existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setIme(veterinar.getIme());
        existing.setPrezime(veterinar.getPrezime());
        existing.setSpecijalizacija(veterinar.getSpecijalizacija());

        return repository.save(existing);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}