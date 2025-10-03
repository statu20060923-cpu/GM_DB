package com.example.demo.entity.characterscasts;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.example.demo.entity.casts.Casts;
import com.example.demo.entity.characters.Characters;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "characters_casts")
public class CharactersCasts {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long characters_casts_id;

	@ManyToOne
	@JoinColumn(name = "cast_id", nullable = false)
	private Casts cast;

	@ManyToOne
	@JoinColumn(name = "character_id", nullable = false)
	private Characters character;
	
	

}
