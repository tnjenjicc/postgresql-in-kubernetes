package org.unibl.etf.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.unibl.etf.model.Terapija;
import org.unibl.etf.repository.TerapijaRepository;

@Service
public class TerapijaService {

	@Autowired
    private TerapijaRepository repository;


    public List<Terapija> findAll() {
        return repository.findAll();
    }

    public Terapija findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public Terapija save(Terapija terapija) {
        return repository.save(terapija);
    }
    
    public Terapija update(Integer id, Terapija terapija) {
        Terapija existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setNaziv(terapija.getNaziv());
        existing.setDoza(terapija.getDoza());
        existing.setTrajanje(terapija.getTrajanje());
        existing.setOpis(terapija.getOpis());
        existing.setPregled(terapija.getPregled());

        return repository.save(existing);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}