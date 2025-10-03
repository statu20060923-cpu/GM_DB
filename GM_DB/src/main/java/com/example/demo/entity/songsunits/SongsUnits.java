package com.example.demo.entity.songsunits;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.example.demo.entity.songs.Songs;
import com.example.demo.entity.units.Units;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "songs_units")
public class SongsUnits {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long songs_units_id;

    @ManyToOne
    @JoinColumn(name = "song_id", nullable = false)
    private Songs song;
	
	@ManyToOne
	@JoinColumn(name = "unit_id", nullable = false)
	private Units unit;
	
	


}
