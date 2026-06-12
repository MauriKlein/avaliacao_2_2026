package com.clinica_veterinaria.dtos;

import com.clinica_veterinaria.entity.clinica;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.*;

@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor


public class clinicaRequestDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 80)
    private String nome;

    @NotBlank(message = "Espécie é obrigatória")
    private String especie;

    @NotNull(message = "Idade é obrigatória")
    @Min(0)
    private Integer idade;

    @NotNull(message = "Peso é obrigatório")
    @Positive
    private Double peso;


    public static clinica dtoToEntity(clinicaRequestDTO clinicaRequestDTO) {
        return clinica.builder()
                .nome(clinicaRequestDTO.getNome())
                .especie(clinicaRequestDTO.getEspecie())
                .idade(clinicaRequestDTO.getIdade())
                .peso(clinicaRequestDTO.getPeso())
                .build();
    }
}


