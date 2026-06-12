package com.clinica_veterinaria.dtos;

import com.clinica_veterinaria.entity.Clinica;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClinicaResponseDto {
    private Long id;
    private String nome;
    private BigDecimal preco;
    private String especie;
    private Integer idade;
    private Double peso;
    private String codigoProntulado = java.util.UUID.randomUUID().toString();
    private LocalDate ultimaConsulta;

    public static ClinicaResponseDto entityToDto(Clinica clinica){
        return ClinicaResponseDto.builder()
                .nome(clinica.getNome())
                .preco(clinica.getPreco())
                .especie(clinica.getEspecie())
                .idade(clinica.getIdade())
                .peso(clinica.getPeso())
                .codigoProntulado(clinica.getCodigoProntulado())
                .ultimaConsulta(clinica.getUltimaConsulta())
                .build();
    }
}
