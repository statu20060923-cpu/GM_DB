package com.example.demo.entity.songscreators;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.example.demo.entity.creators.Creators;
import com.example.demo.entity.role.Role;
import com.example.demo.entity.songs.Songs;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "songs_creators")

public class SongsCreators {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long songs_creators_id;

	@ManyToOne
	@JoinColumn(name = "song_id", nullable = false)
	private Songs song;

	@ManyToOne
	@JoinColumn(name = "creator_id", nullable = false)
	private Creators creator;

	@ManyToOne
	@JoinColumn(name = "role_id", nullable = false)
	private Role role;

}
