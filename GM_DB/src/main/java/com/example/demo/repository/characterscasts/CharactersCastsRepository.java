package com.example.demo.repository.characterscasts;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.characterscasts.CharactersCasts;

@Repository
public interface CharactersCastsRepository extends JpaRepository<CharactersCasts, Long> {

}
