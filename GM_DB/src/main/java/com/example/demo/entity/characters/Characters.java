package com.example.demo.entity.characters;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.example.demo.entity.characterscasts.CharactersCasts;
import com.example.demo.entity.unitscharacters.UnitsCharacters;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "characters")
public class Characters {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long character_id;

	private String full_name;
	private String full_name_reading;
	private String family_name;
	private String family_name_reading;
	private String first_name;
	private String first_name_reading;

	// Characters エンティティと関連付け
	@OneToMany(mappedBy = "character")
	private Set<CharactersCasts> charactersCasts;


	
	@OneToMany(mappedBy = "character")
	private Set<UnitsCharacters> uinitsCharacters;

}
