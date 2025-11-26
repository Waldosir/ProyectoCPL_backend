package org.caja.ideal.MedicCRUDApplication.controller;

import org.caja.ideal.MedicCRUDApplication.entity.models.Medico;
import org.caja.ideal.MedicCRUDApplication.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/medico")
public class MedicoController {
    @Autowired
    private MedicoService medicoService;

    @PostMapping
    public ResponseEntity<Medico> createMedico(@RequestBody Medico medico) {
        return ResponseEntity.ok(medicoService.createMedico(medico));
    }

    @GetMapping
    public ResponseEntity<List<Medico>> getAllMedicos() {
        return ResponseEntity.ok(medicoService.getAllMedicos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medico> getOneMedico(@PathVariable Integer id) {
        return ResponseEntity.ok(medicoService.getOneMedico(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Medico> updateMedico(@PathVariable Integer id, @RequestBody Medico medico) {
        return ResponseEntity.ok(medicoService.updateMedico(id, medico));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedico(@PathVariable Integer id) {
        medicoService.deleteMedico(id);
        return ResponseEntity.noContent().build();
    }
}
