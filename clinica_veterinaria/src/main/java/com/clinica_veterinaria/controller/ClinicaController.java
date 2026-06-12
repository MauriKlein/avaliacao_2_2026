package com.clinica_veterinaria.controller;

import com.clinica_veterinaria.dtos.clinicaRequestDTO;
import com.clinica_veterinaria.dtos.clinicaResponseDTO;
import com.clinica_veterinaria.service.ClinicaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("api/clinica")
public class ClinicaController {
    @Autowired
    private ClinicaService clinicaService;

    @PostMapping

    public clinicaResponseDTO save(@RequestBody @Valid clinicaRequestDTO clinicaRequestDTO) {
        return clinicaService.save(clinicaRequestDTO);
    }

}

