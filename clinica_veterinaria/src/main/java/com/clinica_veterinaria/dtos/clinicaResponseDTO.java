package com.clinica_veterinaria.dtos;

import ch.qos.logback.core.status.Status;
import com.clinica_veterinaria.entity.clinica;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class clinicaResponseDTO {
    private Long id;
    private String nome;
    private String especie;
    private Integer idade;
    private Status statusAtendimento;

    public static clinicaResponseDTO fromEntity(clinica entity) {
        return clinicaResponseDTO.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .especie(entity.getEspecie())
                .idade(entity.getIdade())

                .build();
    }
}
