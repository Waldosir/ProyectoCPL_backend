package org.caja.ideal.MedicCRUDApplication.service;

import java.util.List;

import org.caja.ideal.MedicCRUDApplication.entity.models.Cita;

public interface CitaService {
    Cita createCita(Cita cita);
    List<Cita> getAllCitas();
    Cita getOneCita(Integer id);
    Cita updateCita(Integer id, Cita cita);
    void deleteCita(Integer id);

    // obtener todas las citas de un paciente
    List<Cita> getCitasByPaciente(Integer pacienteId);
}
