package com.example.demo.repository.Creators;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.creators.Creators;

@Repository
public interface CreatorsRepository extends JpaRepository<Creators, Long>{

}
