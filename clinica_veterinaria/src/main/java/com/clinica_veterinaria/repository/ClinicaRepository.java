package com.clinica_veterinaria.repository;

import com.clinica_veterinaria.entity.clinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ClinicaRepository extends JpaRepository<clinica, Long> {
}

