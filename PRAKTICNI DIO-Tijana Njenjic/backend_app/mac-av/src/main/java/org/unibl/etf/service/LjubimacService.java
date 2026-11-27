package org.unibl.etf.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.unibl.etf.model.Ljubimac;
import org.unibl.etf.repository.LjubimacRepository;

@Service
public class LjubimacService {

	@Autowired
    private LjubimacRepository repository;

    public List<Ljubimac> findAll() {
        return repository.findAll();
    }

    public Ljubimac findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public Ljubimac save(Ljubimac ljubimac) {
        return repository.save(ljubimac);
    }
    
    public Ljubimac update(Integer id, Ljubimac ljubimac) {
        Ljubimac existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setIme(ljubimac.getIme());
        existing.setVrsta(ljubimac.getVrsta());
        existing.setRasa(ljubimac.getRasa());
        existing.setDatumRodjenja(ljubimac.getDatumRodjenja());
        existing.setVlasnik(ljubimac.getVlasnik());

        return repository.save(existing);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}