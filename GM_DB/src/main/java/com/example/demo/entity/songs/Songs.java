package com.example.demo.entity.songs;

import java.sql.Date;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.example.demo.entity.songscreators.SongsCreators;
import com.example.demo.entity.songsunits.SongsUnits;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "songs")
public class Songs {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long song_id;

	private String song_name;

	private String song_name_reading;

	private Date release_day;
	
	private String youtube_url;

	//songsUnitsとマッピング
	@OneToMany(mappedBy = "song")
	private Set<SongsUnits> songsUnits;

	@OneToMany(mappedBy = "song")
	private Set<SongsCreators> songsCreators;
	
}
