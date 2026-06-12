package com.clinica_veterinaria.repository;

import com.clinica_veterinaria.entity.Animais;
import com.clinica_veterinaria.entity.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnimalRepository extends JpaRepository<Animais, Long> {
    Optional<Animais> findByEspecie(String especie);
    List<Animais> findByEspecieContainingIgnoreCase(String especie);
    Optional<List<Animais>> findByNome(String nome);
    List<Animais> findAnimaisByStatusAtendimento(Status statusAtendimento);

}
