package com.clinica_veterinaria.service;

import com.clinica_veterinaria.dtos.AnimalRequestDTO;
import com.clinica_veterinaria.dtos.AnimalResponseDTO;
import com.clinica_veterinaria.entity.Animal;
import com.clinica_veterinaria.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AnimalService {

    @Autowired
    private AnimalRepository animalRepository;

    public AnimalResponseDTO save(AnimalRequestDTO animalRequestDTO) {
        Animal animal = animalRepository.save(AnimalRequestDTO.dtoToEntity(animalRequestDTO));
        return AnimalResponseDTO.entityToDto(animal);
    }

    public List<AnimalResponseDTO> findAll() {
        return animalRepository.findAll().stream().map(AnimalResponseDTO::entityToDto).toList();
    }

    public List<Animal> findByEspecieContainingIgnoreCase(String especie){
        return animalRepository.findByEspecieContainingIgnoreCase(especie);
    }

    public AnimalResponseDTO findById(Long id) {
        return AnimalResponseDTO.entityToDto(animalRepository.findById(id).get());
    }

    public AnimalResponseDTO updateAnimal(Long id, AnimalRequestDTO animalRequestDTO) {
        Optional<Animal> animalSalvo = animalRepository.findById(id);
        if (animalSalvo.isPresent()) {
            Animal animal = animalSalvo.get();
            animal.setNome(animalRequestDTO.getNome());
            animal.setEspecie(animalRequestDTO.getEspecie());
            animal.setIdade(animalRequestDTO.getIdade());
            animal.setPeso(animalRequestDTO.getPeso());
            return AnimalResponseDTO.entityToDto(animalRepository.save(animal));
        }
        throw new RuntimeException("Esse Id não é existente");
    }
    public void deleteById(long id) {
        animalRepository.deleteById(id);
    }

}

