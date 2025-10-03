package com.example.demo.entity.unitscharacters;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.example.demo.entity.characters.Characters;
import com.example.demo.entity.units.Units;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "units_characters")
public class UnitsCharacters {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long units_characters_id;
	
	
	@ManyToOne
	@JoinColumn(name = "character_id", nullable = false)
	private Characters character;

	
	@ManyToOne
	@JoinColumn(name = "unit_id", nullable = false)
	private  Units unit;

	
}
