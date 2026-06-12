package com.clinica_veterinaria.dtos;

import com.clinica_veterinaria.entity.Animal;
import com.clinica_veterinaria.entity.statusAtendimento;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AnimalResponseDTO {

    private Long id;
    private String nome;
    private String especie;
    private Integer idade;
    private statusAtendimento statusAtendimento;

    public static AnimalResponseDTO entityToDto(Animal animal){
        return AnimalResponseDTO.builder()
                .id(animal.getId())
                .nome(animal.getNome())
                .especie(animal.getEspecie())
                .idade(animal.getIdade())
                .statusAtendimento(animal.getStatusAtendimento())
                .build();
    }
}
