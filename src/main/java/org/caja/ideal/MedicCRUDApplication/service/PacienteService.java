package org.caja.ideal.MedicCRUDApplication.service;

import java.util.List;

import org.caja.ideal.MedicCRUDApplication.entity.models.Paciente;

public interface PacienteService {
    Paciente createPaciente(Paciente paciente);
    List<Paciente> getAllPacientes();
    Paciente getOnePaciente(Integer id);
    Paciente updatePaciente(Integer id, Paciente paciente);
    void deletePaciente(Integer id);
}
