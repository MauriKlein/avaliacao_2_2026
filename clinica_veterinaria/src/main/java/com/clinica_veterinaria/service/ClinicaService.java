package com.clinica_veterinaria.service;

import com.clinica_veterinaria.dtos.ClinicaRequestDto;
import com.clinica_veterinaria.dtos.ClinicaResponseDto;
import com.clinica_veterinaria.entity.Clinica;
import com.clinica_veterinaria.repository.ClinicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class ClinicaService {


    @Autowired
    private ClinicaRepository clinicaRepository;

    public ClinicaResponseDto save(ClinicaRequestDto dto) {
        Clinica clinica = clinicaRepository.save(ClinicaRequestDto.dtoToEntity(dto));
        return ClinicaResponseDto.entityToDto(clinica);
        }

    public ClinicaResponseDto findById(Long id){
        return ClinicaResponseDto.entityToDto((clinicaRepository.findById(id).get()));
        }

    public List<Clinica> findall() {
        return clinicaRepository.findAll();

    }


    public ClinicaResponseDto updateEvento(Long id, ClinicaRequestDto clinicaRequestDto) {
        Optional<Clinica> fichaSalva = clinicaRepository.findById(id);
        if (fichaSalva.isPresent()) {
            Clinica clinica = fichaSalva.get();
            clinica.setNome(clinicaRequestDto.getNome());
            clinica.setEspecie(clinicaRequestDto.getEspecie());
            clinica.setIdade(clinica.getIdade());


        }
        throw new RuntimeException("Ficha não encontrada...");
    }

    public String deletarFicha(Long id) {
        Optional<Clinica> clinica = clinicaRepository.findById(id);
        if (clinica.isPresent()) {
            clinicaRepository.deleteById(clinica.get().getId());
            return "Ficha deletada com sucesso!!!";
        } else {
            return "Ficha não encontrada com esse ID... : " + id;
        }
    }

    public List<Clinica> findAllEspecies(String especies){
       return clinicaRepository.findAll(especies).get();
       }

    }
