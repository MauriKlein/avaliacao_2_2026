package com.clinica_veterinaria.dto;

import com.clinica_veterinaria.entity.Animais;
import com.clinica_veterinaria.entity.enums.Status;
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
    private Status statusAtendimento;





    public static AnimalResponseDTO fromEntity(Animais entity) {
        return AnimalResponseDTO.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .especie(entity.getEspecie())
                .idade(entity.getIdade())
                .statusAtendimento(entity.getStatusAtendimento())
                .build();
    }
}
