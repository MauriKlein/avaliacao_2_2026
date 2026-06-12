package com.clinica_veterinaria.controller;

import com.clinica_veterinaria.dtos.AnimalRequestDTO;
import com.clinica_veterinaria.dtos.AnimalResponseDTO;
import com.clinica_veterinaria.entity.Animal;
import com.clinica_veterinaria.service.AnimalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@ControllerAdvice
@CrossOrigin
@RestController
@RequestMapping("api/animal")
public class AnimalController {

    @Autowired
    private AnimalService animalService;

    @PostMapping
    public AnimalResponseDTO save(@RequestBody AnimalRequestDTO animalRequestDTO) {
        return animalService.save(animalRequestDTO);
    }

    @GetMapping()
    public List<AnimalResponseDTO> findAll() {
        return animalService.findAll();
    }
    @GetMapping("especie/cachorro")
    public List<Animal> findAllPorEspecie(@PathVariable String especie) {
        return animalService.findByEspecieContainingIgnoreCase(especie);
    }
    @GetMapping("{id}")
    public AnimalResponseDTO findById(@PathVariable Long id) {
        return animalService.findById(id);
    }
    @PutMapping("/{id}")
    public AnimalResponseDTO update(@PathVariable Long id, @RequestBody AnimalRequestDTO animalRequestDTO){
        return animalService.updateAnimal(id, animalRequestDTO);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        animalService.deleteById(id);
    }
}
