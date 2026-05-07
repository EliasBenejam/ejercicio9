package com.utn.ejercicio9.repositories;

import com.utn.ejercicio9.entities.PerfilProductor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerfilProductorRepository extends JpaRepository<PerfilProductor, Long> {
}