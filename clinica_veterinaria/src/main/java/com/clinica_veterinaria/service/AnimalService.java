package com.clinica_veterinaria.service;

import com.clinica_veterinaria.dtos.AnimalRequestDTO;
import com.clinica_veterinaria.dtos.AnimalResponseDTO;
import com.clinica_veterinaria.entity.Animal;
import com.clinica_veterinaria.entity.Estatistica;
import com.clinica_veterinaria.entity.Status;
import com.clinica_veterinaria.handlers.MinhaException;
import com.clinica_veterinaria.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AnimalService {

    @Autowired
    private AnimalRepository animalRepository;

    public List<AnimalResponseDTO> buscarTodosAnimais() {
        return animalRepository.findAll()
                .stream()
                .map(AnimalResponseDTO::from)
                .toList();
    }

    public AnimalResponseDTO buscarAnimalPorId(Long id) {
        return animalRepository.findById(id).map(AnimalResponseDTO::from)
                .orElseThrow(() -> new MinhaException("Animal não encontrado com ID: " + id));
    }

    public AnimalResponseDTO criarAnimal(AnimalRequestDTO animalRequestDTO) {
        return AnimalResponseDTO.from(animalRepository.save(AnimalRequestDTO.toEntity(animalRequestDTO)));
    }

    public AnimalResponseDTO editarAnimal(Long id, AnimalRequestDTO animalRequestDTO) {
        Animal animalSalvo = animalRepository.findById(id).orElseThrow(
                () -> new MinhaException("Animal não encontrado com ID: " + id)
        );
        animalSalvo.setNome(animalRequestDTO.getNome() != null ? animalRequestDTO.getNome() : animalSalvo.getNome());
        animalSalvo.setEspecie(animalRequestDTO.getEspecie() != null ? animalRequestDTO.getEspecie() : animalSalvo.getEspecie());
        animalSalvo.setIdade(animalRequestDTO.getIdade() != null ? animalRequestDTO.getIdade() : animalSalvo.getIdade());
        animalSalvo.setPeso(animalRequestDTO.getPeso() != null ? animalRequestDTO.getPeso() : animalSalvo.getPeso());
        animalSalvo.setUltimaConsulta(LocalDate.now());
        animalSalvo.setStatusAtendimento(animalRequestDTO != null && animalRequestDTO.getIdade() < 1 ? Status.FILHOTE : animalRequestDTO != null && animalRequestDTO.getIdade() > 8 ? Status.IDOSO : Status.ADULTO);
        return AnimalResponseDTO.from(animalRepository.save(animalSalvo));

    }

    public void deletarAnimal(Long id) {
        Animal animalSalvo = animalRepository.findById(id).orElseThrow(
                () -> new MinhaException("Animal não encontrado com ID: " + id)
        );
        animalRepository.delete(animalSalvo);
    }

    public List<AnimalResponseDTO> buscarAnimaisPorEspecie(String especie) {
        return animalRepository.findByEspecieContainingIgnoreCase(especie)
                .stream()
                .map(AnimalResponseDTO::from)
                .toList();
    }

    public List<AnimalResponseDTO> buscarAnimaisPorStatus(Status status) {
        return animalRepository.findAllByStatusAtendimento(status)
                .stream()
                .map(AnimalResponseDTO::from)
                .toList();
    }

    public Estatistica totalDeAnimaisCadastrados() {
        Estatistica estatistica = new Estatistica();
        estatistica.setTotalAnimais((int) animalRepository.count());
        return estatistica;
    }

}
