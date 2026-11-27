package org.unibl.etf.model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;



@Entity
@NamedQuery(name="Pregled.findAll", query="SELECT p FROM Pregled p")
public class Pregled implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Temporal(TemporalType.DATE)
	private Date datum;

	private String opis;

	@ManyToOne
	private Ljubimac ljubimac;

	@ManyToOne
	private Veterinar veterinar;

	@JsonIgnore
	@OneToMany(mappedBy="pregled")
	private List<Terapija> terapijas;

	public Pregled() {
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Date getDatum() {
		return this.datum;
	}

	public void setDatum(Date datum) {
		this.datum = datum;
	}

	public String getOpis() {
		return this.opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}

	public Ljubimac getLjubimac() {
		return this.ljubimac;
	}

	public void setLjubimac(Ljubimac ljubimac) {
		this.ljubimac = ljubimac;
	}

	public Veterinar getVeterinar() {
		return this.veterinar;
	}

	public void setVeterinar(Veterinar veterinar) {
		this.veterinar = veterinar;
	}

	public List<Terapija> getTerapijas() {
		return this.terapijas;
	}

	public void setTerapijas(List<Terapija> terapijas) {
		this.terapijas = terapijas;
	}

	public Terapija addTerapija(Terapija terapija) {
		getTerapijas().add(terapija);
		terapija.setPregled(this);

		return terapija;
	}

	public Terapija removeTerapija(Terapija terapija) {
		getTerapijas().remove(terapija);
		terapija.setPregled(null);

		return terapija;
	}

}