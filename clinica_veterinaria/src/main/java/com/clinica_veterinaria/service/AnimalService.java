package com.clinica_veterinaria.service;

import com.clinica_veterinaria.dto.AnimalRequestDTO;
import com.clinica_veterinaria.dto.AnimalResponseDTO;
import com.clinica_veterinaria.entity.Animais;
import com.clinica_veterinaria.entity.enums.Status;
import com.clinica_veterinaria.handlers.MinhaException;
import com.clinica_veterinaria.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class AnimalService {
    @Autowired
    private AnimalRepository animalRepository;

    public AnimalResponseDTO save(AnimalRequestDTO dto) {
        Optional<List<Animais>>  animalSalvoPorNome = animalRepository.findByNome(dto.getNome());
        Optional<Animais>  animalSalvoPorEspecie = animalRepository.findByEspecie(dto.getEspecie());

        if (!animalSalvoPorNome.isEmpty() && !animalSalvoPorEspecie.isEmpty()) {
            throw new MinhaException("Já existe um animal com esse nome e essa especie");
        }
        return AnimalResponseDTO.fromEntity(animalRepository.save(AnimalRequestDTO.dtoToEntity(dto)));
    }

    public AnimalResponseDTO findById(Long id) {
        Animais animal = animalRepository.findById(id)
                .orElseThrow(() -> new MinhaException("Animal nao encontrado para o id: " + id));
        return AnimalResponseDTO.fromEntity(animal);
    }

    public Optional<Animais> listarAnimaisPorEspecie(String especie) {
        return animalRepository.findByEspecie(especie);
    }


    public List<AnimalResponseDTO> findAll() {
        return animalRepository.findAll().stream()
                .map(AnimalResponseDTO::fromEntity)
                .toList();
    }

    public List<Animais> listarAnimaisPorIdoso(Status statusAtendimento) {
        return animalRepository.findAnimaisByStatusAtendimento(statusAtendimento);
    }

    public Animais update(Long id, AnimalRequestDTO dto) {
        Optional<Animais> animal = animalRepository.findById(id);

        if (animal.isPresent()) {
            Animais animalExistente = animal.get();


            animalExistente.setNome(dto.getNome() != null ?
                    dto.getNome() : animal.get().getNome());

            animalExistente.setEspecie(dto.getEspecie() != null ?
                    dto.getEspecie() : animal.get().getEspecie());

            animalExistente.setIdade(dto.getIdade() != null ?
                    dto.getIdade() : animal.get().getIdade());

            animalExistente.setPeso(dto.getPeso() != null ?
                    dto.getPeso() : animal.get().getPeso());

            return animalRepository.save(animalExistente);
        }
        throw new RuntimeException("Animal nao encontrado para o id: " + id);

    }
    public void delete(Long id) {
        if (!animalRepository.existsById(id)) {
            throw new MinhaException("Animal nao encontrado para o id: " + id);
        }
        animalRepository.deleteById(id);
    }
}
