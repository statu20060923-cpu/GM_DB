package com.example.demo.repository.characters;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.characters.Characters;

@Repository
public interface CharactersRepository extends JpaRepository<Characters, Long> {

}
