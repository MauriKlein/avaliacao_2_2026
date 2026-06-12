package com.clinica_veterinaria.controller;

import com.clinica_veterinaria.dtos.AnimalRequestDTO;
import com.clinica_veterinaria.dtos.AnimalResponseDTO;
import com.clinica_veterinaria.entity.Estatistica;
import com.clinica_veterinaria.entity.Status;
import com.clinica_veterinaria.service.AnimalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/animais")
public class AnimalController {

    @Autowired
    private AnimalService animalService;

    @PostMapping
    public AnimalResponseDTO criarAnimal(@RequestBody @Valid AnimalRequestDTO animalRequestDTO) {
        return animalService.criarAnimal(animalRequestDTO);
    }

    @GetMapping
    public List<AnimalResponseDTO> buscarTodosOsAnimais() {
        return animalService.buscarTodosAnimais();
    }

    @GetMapping("/{id}")
    public AnimalResponseDTO buscarAnimalPorId(@PathVariable Long id) {
        return animalService.buscarAnimalPorId(id);
    }

    @PutMapping("/{id}")
    public AnimalResponseDTO EditarAnimal(@PathVariable Long id, @RequestBody @Valid AnimalRequestDTO animalRequestDTO) {
        return animalService.editarAnimal(id, animalRequestDTO);
    }

    @DeleteMapping("/{id}")
    public void deletarAnimal(@PathVariable Long id) {
        animalService.deletarAnimal(id);
    }

    @GetMapping("especie/{especie}")
    public List<AnimalResponseDTO> buscarAnimaisPorEspecie(@PathVariable String especie) {
        return animalService.buscarAnimaisPorEspecie(especie);
    }

    @GetMapping("idosos")
    public List<AnimalResponseDTO> buscarAnimaisIdosos() {
        return animalService.buscarAnimaisPorStatus(Status.IDOSO);
    }

    @GetMapping("estatisticas/total")
    public Estatistica totalDeAnimaisCadastrados() {
        return animalService.totalDeAnimaisCadastrados();
    }
}
