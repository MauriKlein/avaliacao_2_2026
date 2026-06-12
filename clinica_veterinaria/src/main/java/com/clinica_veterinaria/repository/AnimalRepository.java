package com.clinica_veterinaria.repository;

import com.clinica_veterinaria.entity.Animal;
import com.clinica_veterinaria.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnimalRepository extends JpaRepository<Animal,Long> {
    List<Animal> findByEspecieContainingIgnoreCase(String especie);
    List<Animal> findAllByStatusAtendimento(Status status);
}
