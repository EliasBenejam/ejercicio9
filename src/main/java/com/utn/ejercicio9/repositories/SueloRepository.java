package com.utn.ejercicio9.repositories;

import com.utn.ejercicio9.entities.Suelo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SueloRepository extends JpaRepository<Suelo, Long> {
}