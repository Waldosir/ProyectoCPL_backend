package org.caja.ideal.shoppingcart.service.impl;

import org.caja.ideal.shoppingcart.entity.models.Paciente;
import org.caja.ideal.shoppingcart.repository.IPacienteRepository;
import org.caja.ideal.shoppingcart.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private IPacienteRepository pacienteRepository;

    @Override
    public Paciente createPaciente(Paciente paciente) {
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
        throw new RuntimeException("Paciente not found");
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
            return pacienteRepository.save(existing);
        }
        throw new RuntimeException("Paciente not found");
    }

    @Override
    public void deletePaciente(Integer id) {
        pacienteRepository.deleteById(id);
    }
}
