package com.clinica_veterinaria.dtos;


import com.clinica_veterinaria.entity.Animal;
import com.clinica_veterinaria.entity.statusAtendimento;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class AnimalRequestDTO {
    @Size(min = 3, message = "Obrigatório, mínimo 3 caracteres")
    private String nome;

    @NotBlank(message = "Deve ser obrigatorio")
    private String especie;

    @NotNull(message = "Deve ser maior ou igual a 0")
    private Integer idade;

    @Positive(message = "O valor deve ser positivo")
    private Double peso;

    public static Animal dtoToEntity(AnimalRequestDTO animalRequestDTO) {
        return Animal.builder()
                .nome(animalRequestDTO.getNome())
                .especie(animalRequestDTO.getEspecie())
                .idade(animalRequestDTO.getIdade())
                .peso(animalRequestDTO.getPeso())
                .codigoProntuario(UUID.randomUUID().toString())
                .statusAtendimento(animalRequestDTO.getIdade() < 1 ? statusAtendimento.FILHOTE :
                        animalRequestDTO.getIdade() > 8 ? statusAtendimento.IDOSO :
                        statusAtendimento.ADULTO)
                .build();
    }
}