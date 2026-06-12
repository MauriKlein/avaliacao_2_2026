package com.clinica_veterinaria.dtos;

import com.clinica_veterinaria.entity.Clinica;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@Builder
@AllArgsConstructor
@Data
public class ClinicaRequestDto {

    @Size(min = 0, message = "O nome deve ter no minimo 3 carateres")
    private String nome;

    @NotBlank( message = "a especie deve ser declarada")
    private String especie;

    @Positive(message = "A idade deve ser maior ou igual a 0" )
    private Integer idade;

    @NotNull (message = "O peso deve ser maior que 0 ")
    private Double peso;


    public static Clinica dtoToEntity(ClinicaRequestDto dto) {
        return Clinica.builder()
                .nome(dto.nome)
                .especie(dto.especie)
                .idade(dto.idade)
                .codigoProntulado(java.util.UUID.randomUUID().toString())
                .build();
    }
}
