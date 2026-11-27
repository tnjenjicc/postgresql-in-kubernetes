package org.unibl.etf.model;

import java.io.Serializable;
import jakarta.persistence.*;



@Entity
@NamedQuery(name="Terapija.findAll", query="SELECT t FROM Terapija t")
public class Terapija implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private String doza;

	private String naziv;

	private String opis;

	private String trajanje;

	@ManyToOne
	private Pregled pregled;

	public Terapija() {
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDoza() {
		return this.doza;
	}

	public void setDoza(String doza) {
		this.doza = doza;
	}

	public String getNaziv() {
		return this.naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public String getOpis() {
		return this.opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}

	public String getTrajanje() {
		return this.trajanje;
	}

	public void setTrajanje(String trajanje) {
		this.trajanje = trajanje;
	}

	public Pregled getPregled() {
		return this.pregled;
	}

	public void setPregled(Pregled pregled) {
		this.pregled = pregled;
	}

}