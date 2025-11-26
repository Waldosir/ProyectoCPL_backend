package org.caja.ideal.MedicCRUDApplication.controller;

import org.caja.ideal.MedicCRUDApplication.entity.models.Paciente;
import org.caja.ideal.MedicCRUDApplication.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/paciente")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @PostMapping
    public ResponseEntity<Paciente> createPaciente(@Valid @RequestBody Paciente paciente) {
        return ResponseEntity.ok(pacienteService.createPaciente(paciente));
    }

    @GetMapping
    public ResponseEntity<List<Paciente>> getAllPacientes() {
        return ResponseEntity.ok(pacienteService.getAllPacientes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paciente> getOnePaciente(@PathVariable Integer id) {
        return ResponseEntity.ok(pacienteService.getOnePaciente(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Paciente> updatePaciente(@PathVariable Integer id, @Valid @RequestBody Paciente paciente) {
        return ResponseEntity.ok(pacienteService.updatePaciente(id, paciente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaciente(@PathVariable Integer id) {
        pacienteService.deletePaciente(id);
        return ResponseEntity.noContent().build();
    }
}
