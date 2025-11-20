package org.caja.ideal.shoppingcart.service;

import org.caja.ideal.shoppingcart.entity.models.Paciente;

import java.util.List;

public interface PacienteService {
    Paciente createPaciente(Paciente paciente);
    List<Paciente> getAllPacientes();
    Paciente getOnePaciente(Integer id);
    Paciente updatePaciente(Integer id, Paciente paciente);
    void deletePaciente(Integer id);
}
