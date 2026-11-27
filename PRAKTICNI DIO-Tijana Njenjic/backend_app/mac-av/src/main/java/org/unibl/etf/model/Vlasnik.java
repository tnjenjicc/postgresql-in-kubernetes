package org.unibl.etf.model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@NamedQuery(name="Vlasnik.findAll", query="SELECT v FROM Vlasnik v")
public class Vlasnik implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	private String ime;

	private String prezime;

	private String telefon;

	@JsonIgnore
	@OneToMany(mappedBy="vlasnik")
	private List<Ljubimac> ljubimacs;

	public Vlasnik() {
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getIme() {
		return this.ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getPrezime() {
		return this.prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

	public String getTelefon() {
		return this.telefon;
	}

	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}

	public List<Ljubimac> getLjubimacs() {
		return this.ljubimacs;
	}

	public void setLjubimacs(List<Ljubimac> ljubimacs) {
		this.ljubimacs = ljubimacs;
	}

	public Ljubimac addLjubimac(Ljubimac ljubimac) {
		getLjubimacs().add(ljubimac);
		ljubimac.setVlasnik(this);

		return ljubimac;
	}

	public Ljubimac removeLjubimac(Ljubimac ljubimac) {
		getLjubimacs().remove(ljubimac);
		ljubimac.setVlasnik(null);

		return ljubimac;
	}

}