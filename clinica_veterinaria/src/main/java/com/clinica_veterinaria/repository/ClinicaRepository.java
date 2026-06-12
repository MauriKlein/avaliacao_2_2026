package com.clinica_veterinaria.repository;

import com.clinica_veterinaria.entity.Clinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClinicaRepository extends JpaRepository<Clinica, Long> {
    List<Clinica> id(Long id);

    List<Object> findByEspecie(String especie);
}
