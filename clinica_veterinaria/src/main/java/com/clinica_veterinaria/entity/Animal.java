package com.clinica_veterinaria.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@Entity
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String especie;
    private Integer idade;
    private Double peso;
    private String codigoProntuario;
    private LocalDate ultimaConsulta;

    @Enumerated(EnumType.STRING)
    private Status statusAtendimento;

}
