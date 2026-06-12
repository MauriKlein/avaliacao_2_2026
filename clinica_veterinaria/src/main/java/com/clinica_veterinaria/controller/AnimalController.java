package com.clinica_veterinaria.controller;

import com.clinica_veterinaria.dto.AnimalRequestDTO;
import com.clinica_veterinaria.dto.AnimalResponseDTO;
import com.clinica_veterinaria.entity.Animais;
import com.clinica_veterinaria.entity.enums.Status;
import com.clinica_veterinaria.service.AnimalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("api/animais")
public class AnimalController {
    @Autowired
    private AnimalService animalService;

    @PostMapping
    public AnimalResponseDTO save(@Valid @RequestBody AnimalRequestDTO animalRequestDTO) {
        return animalService.save(animalRequestDTO);
    }

    @GetMapping("{id}")
    public AnimalResponseDTO findById(@PathVariable Long id) {
        return animalService.findById(id);
    }
    @GetMapping("/especie/{especie}")
    public Optional<Animais> buscarAnimalPorEspecie(@PathVariable String especie) {
        return animalService.listarAnimaisPorEspecie(especie);
    }
    @GetMapping
    public List<AnimalResponseDTO> findAll() {
        return animalService.findAll();
    }


    @GetMapping("/animais/{idoso}")
    public List<Animais> buscarIdoso(@PathVariable Status idoso) {
        return animalService.listarAnimaisPorIdoso(idoso);
    }


    @PutMapping("{id}")
    public Animais update(@PathVariable Long id, @Valid @RequestBody AnimalRequestDTO animalRequestDTO) {
        return animalService.update(id, animalRequestDTO);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Long id) {
        animalService.delete(id);
    }
}
