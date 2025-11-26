package org.caja.ideal.MedicCRUDApplication.service.impl;

import org.caja.ideal.MedicCRUDApplication.entity.models.Paciente;
import org.caja.ideal.MedicCRUDApplication.repository.IPacienteRepository;
import org.caja.ideal.MedicCRUDApplication.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private IPacienteRepository pacienteRepository;

    @Override
    public Paciente createPaciente(Paciente paciente) {
        if (paciente.getCurp() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CURP es requerido");
        }
        // normalize
        String curpNormalized = paciente.getCurp().toUpperCase();
        paciente.setCurp(curpNormalized);

        // verificar duplicado
        if (pacienteRepository.existsByCurp(curpNormalized)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "CURP ya existe");
        }

        return pacienteRepository.save(paciente);
    }

    @Override
    public List<Paciente> getAllPacientes() {
        return pacienteRepository.findAll();
    }

    @Override
    public Paciente getOnePaciente(Integer id) {
        Optional<Paciente> optional = pacienteRepository.findById(id);
        if (optional.isPresent()) {
            return optional.get();
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Paciente no encontrado");
    }

    @Override
    public Paciente updatePaciente(Integer id, Paciente paciente) {
        Optional<Paciente> optional = pacienteRepository.findById(id);
        if (optional.isPresent()) {
            Paciente existing = optional.get();
            existing.setNombre(paciente.getNombre());
            existing.setApellidoPaterno(paciente.getApellidoPaterno());
            existing.setApellidoMaterno(paciente.getApellidoMaterno());
            existing.setCorreo(paciente.getCorreo());
            existing.setTelefono(paciente.getTelefono());
            // CURP: si viene y cambia, normalizar y verificar unicidad
            if (paciente.getCurp() != null) {
                String newCurp = paciente.getCurp().toUpperCase();
                if (!newCurp.equals(existing.getCurp())) {
                    if (pacienteRepository.existsByCurp(newCurp)) {
                        throw new ResponseStatusException(HttpStatus.CONFLICT, "CURP ya existe");
                    }
                    existing.setCurp(newCurp);
                }
            }
            return pacienteRepository.save(existing);
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Paciente no encontrado");
    }

    @Override
    public void deletePaciente(Integer id) {
        pacienteRepository.deleteById(id);
    }
}
