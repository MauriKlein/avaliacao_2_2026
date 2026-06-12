package com.clinica_veterinaria.dto;

import com.clinica_veterinaria.entity.Animais;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
    public class AnimalRequestDTO {
    @NotBlank
    @Size(min = 3, max = 80, message = "O nome deve ter entre 3 ou 80 caracteres")
    private String nome;
    
    @NotBlank @Size(min = 3, message = "A especie deve ter pelo menos 3 caracteres")
    private String especie;
    
           @Min(value = 0, message = "A idade deve um numero positivo")
    private Integer idade;
    
         @Min(value = 0, message = "O peso deve um numero positivo")
    private Double peso;

    public static Animais dtoToEntity(AnimalRequestDTO animalRequestDTO) {
        return Animais.builder()
                .nome(animalRequestDTO.getNome())
                .especie(animalRequestDTO.getEspecie())
                .idade(animalRequestDTO.getIdade())
                .peso(animalRequestDTO.getPeso())
                .build();
    }

}


