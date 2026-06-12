package com.clinica_veterinaria.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String especie;
    private Integer idade;
    private Double peso;
    private String codigoProntuario =  java.util.UUID.randomUUID().toString();
    private LocalDate ultimaConsulta;
    @Enumerated(EnumType.STRING)
    private statusAtendimento statusAtendimento;
}
