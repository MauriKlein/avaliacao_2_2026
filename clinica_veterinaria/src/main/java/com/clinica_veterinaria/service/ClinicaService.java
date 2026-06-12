package com.clinica_veterinaria.service;

import com.clinica_veterinaria.dtos.clinicaRequestDTO;
import com.clinica_veterinaria.dtos.clinicaResponseDTO;
import com.clinica_veterinaria.entity.Enum.Status;
import com.clinica_veterinaria.entity.clinica;
import com.clinica_veterinaria.handlers.MinhaException;
import com.clinica_veterinaria.repository.ClinicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClinicaService {
    @Autowired
    private ClinicaRepository clinicaRepository;

    public clinicaResponseDTO save(clinicaRequestDTO dto) {

        return clinicaResponseDTO.fromEntity(clinicaRepository.save(clinicaRequestDTO.dtoToEntity(dto)));
    }
    public clinicaResponseDTO findById(Long id) {
        clinica clinica= clinicaRepository.findById(id)
                .orElseThrow(() -> new MinhaException("animal nao encontrado para o id: " + id));
        return clinicaResponseDTO.fromEntity(clinica);
    }

    public List<clinicaResponseDTO> findAll() {
        return clinicaRepository.findAll().stream()
                .map(clinicaResponseDTO::fromEntity)
                .toList();
    }
    public clinicaResponseDTO update(Long id, clinicaRequestDTO dto) {
        clinica clinica = clinicaRepository.findById(id)
                .orElseThrow(() -> new MinhaException("animal nao encontrado para o id: " + id));

        clinica.setNome(dto.getNome());
        clinica.setEspecie(dto.getEspecie());
        clinica.setIdade(dto.getIdade());
        clinica.setPeso(dto.getPeso());
        return clinicaResponseDTO.fromEntity(clinicaRepository.save(clinica));
    }
    public void delete(Long id) {
        if (!clinicaRepository.existsById(id)) {
            throw new MinhaException("Animal nao encontrado para o id: " + id);
        }
        clinicaRepository.deleteById(id);

    }
}
