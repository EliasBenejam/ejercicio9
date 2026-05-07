package com.utn.ejercicio9.repositories;

import com.utn.ejercicio9.entities.Siembra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SiembraRepository extends JpaRepository<Siembra, Long> {
}