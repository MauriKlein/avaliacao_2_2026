package com.clinica_veterinaria.dtos;

import com.clinica_veterinaria.entity.Animal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AnimalResponseDTO {

    private Long id;
    private String nome;
    private String especie;
    private Integer idade;
    private String statusAtendimento;

    public static  AnimalResponseDTO from(Animal animal){
        return AnimalResponseDTO.builder()
                .id(animal.getId())
                .nome(animal.getNome())
                .especie(animal.getEspecie())
                .idade(animal.getIdade())
                .statusAtendimento(animal.getStatusAtendimento().name())
                .build();
    }
}
