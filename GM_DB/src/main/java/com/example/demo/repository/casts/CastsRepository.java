package com.example.demo.repository.casts;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.casts.Casts;

@Repository
public interface CastsRepository extends JpaRepository<Casts, Long> {

}
