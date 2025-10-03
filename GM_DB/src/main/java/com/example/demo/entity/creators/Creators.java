package com.example.demo.entity.creators;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.example.demo.entity.songscreators.SongsCreators;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "creators")
public class Creators {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long creator_id;

	private String full_name;
	
	@OneToMany(mappedBy = "creator")
	private Set<SongsCreators> songsCreators;
}

