package com.example.demo.entity.units;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.example.demo.entity.songsunits.SongsUnits;
import com.example.demo.entity.unitscharacters.UnitsCharacters;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "units")
public class Units {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long unit_id;

	String unit_name;

	@OneToMany(mappedBy = "unit")
	private Set<UnitsCharacters> uinitsCharacters;

	@OneToMany(mappedBy = "unit")
	private Set<SongsUnits> songsUnits;

}
