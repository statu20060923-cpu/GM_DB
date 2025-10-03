package com.example.demo.repository.songs;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.songs.Songs;

@Repository
public interface SongsRepository extends JpaRepository<Songs, Long>{

}
