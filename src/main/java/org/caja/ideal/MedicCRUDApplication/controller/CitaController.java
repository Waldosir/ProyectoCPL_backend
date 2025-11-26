package org.caja.ideal.MedicCRUDApplication.controller;

import org.caja.ideal.MedicCRUDApplication.entity.models.Cita;
import org.caja.ideal.MedicCRUDApplication.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cita")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @PostMapping
    public ResponseEntity<Cita> createCita(@RequestBody Cita cita) {
        return ResponseEntity.ok(citaService.createCita(cita));
    }

    @GetMapping
    public ResponseEntity<List<Cita>> getAllCitas() {
        return ResponseEntity.ok(citaService.getAllCitas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cita> getOneCita(@PathVariable Integer id) {
        return ResponseEntity.ok(citaService.getOneCita(id));
    }

    @GetMapping("/paciente/{id}")
    public ResponseEntity<List<Cita>> getCitasByPaciente(@PathVariable Integer id) {
        return ResponseEntity.ok(citaService.getCitasByPaciente(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cita> updateCita(@PathVariable Integer id, @RequestBody Cita cita) {
        return ResponseEntity.ok(citaService.updateCita(id, cita));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCita(@PathVariable Integer id) {
        citaService.deleteCita(id);
        return ResponseEntity.noContent().build();
    }
}
