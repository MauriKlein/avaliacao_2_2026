package com.clinica_veterinaria.entity;

import com.clinica_veterinaria.entity.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

import static com.clinica_veterinaria.entity.enums.Status.*;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor
@Builder
public class Animais {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String especie;
    private Integer idade;
    private Double peso;
    private String codigoPontuario;
    private LocalDate ultimaConsulta;
    @Enumerated(EnumType.STRING)
    private Status StatusAtendimento;



    @PrePersist
    public void prePersist() {

        if (ultimaConsulta == null) {
            ultimaConsulta = LocalDate.now();
        }

        if (codigoPontuario == null || codigoPontuario.isBlank()) {
            codigoPontuario = UUID.randomUUID().toString();


        if (idade <= 1)   {
            StatusAtendimento = FILHOTE;

        }
        if (idade >= 2 && idade <= 8)   {
            StatusAtendimento = ADULTO;

            }
        if (idade >8 )   {
            StatusAtendimento = IDOSO;

            }
        }
    }
}
