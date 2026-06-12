package com.clinica_veterinaria.dtos;

import com.clinica_veterinaria.entity.Animal;
import com.clinica_veterinaria.entity.Status;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AnimalRequestDTO {


    @NotBlank(message = "O nome é obrigatório")
    @Size(min = 3, max = 80, message = "O nome deve conter entre 3 e 80 caracteres")
    private String nome;

    @NotBlank(message = "A espécie é obrigatória")
    @Size(min = 3, message = "A espécie deve conter no mínimo 3 caracteres")
    private String especie;

    @NotNull(message = "A idade é obrigatória")
    @Min(value = 0, message = "A idade deve ser maior ou igual a zero")
    private Integer idade;

    @NotNull(message = "O peso é obrigatório")
    @Min(value = 1, message = "O peso deve ser maior que zero")
    private Double peso;

    public static Animal toEntity(AnimalRequestDTO dto) {
        return Animal.builder()
                .nome(dto.getNome())
                .especie(dto.getEspecie())
                .idade(dto.getIdade())
                .peso(dto.getPeso())
                .ultimaConsulta(LocalDate.now())
                .codigoProntuario(UUID.randomUUID().toString())
                .statusAtendimento(dto.getIdade() < 1 ? Status.FILHOTE : dto.getIdade() > 8 ? Status.IDOSO : Status.ADULTO)
                .build();
    }

}
