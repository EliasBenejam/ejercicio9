package com.utn.ejercicio9.repositories;

import com.utn.ejercicio9.entities.Productor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductorRepository extends JpaRepository<Productor, Long> {
}