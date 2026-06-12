package com.clinica_veterinaria.controller;

import com.clinica_veterinaria.dtos.ClinicaRequestDto;
import com.clinica_veterinaria.dtos.ClinicaResponseDto;
import com.clinica_veterinaria.entity.Clinica;
import com.clinica_veterinaria.service.ClinicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/animais")

public class ClinicaController {
    @Autowired
    private ClinicaService clinicaService;

    @PostMapping
    public ClinicaResponseDto criarFicha(@RequestBody ClinicaRequestDto jogoRequestDTO) {
        return clinicaService.save(jogoRequestDTO);

    }

    @GetMapping("/{id}")
    public ClinicaResponseDto findById(@PathVariable Long id) {
        return clinicaService.findById(id);

    }

    @GetMapping("/animais")
    public List<Clinica> findAll() {
        return clinicaService.findall();
    }

    @PutMapping("/{id}")
    public ClinicaResponseDto update(@PathVariable Long id, @RequestBody ClinicaRequestDto eventosRequestDTO){
        return clinicaService.updateEvento(id, eventosRequestDTO);
    }

    @DeleteMapping("/{id}")
    public String deletarFicha(@PathVariable Long id){
        return clinicaService.deletarFicha(id);

    }

    @GetMapping("/{especies}")
    public List<Clinica> findByEspecie(@PathVariable String especies) {
        return clinicaService.findAllEspecies(especies);
    }
}
