package org.caja.ideal.shoppingcart.service;

import org.caja.ideal.shoppingcart.entity.models.Cita;

import java.util.List;

public interface CitaService {
    Cita createCita(Cita cita);
    List<Cita> getAllCitas();
    Cita getOneCita(Integer id);
    Cita updateCita(Integer id, Cita cita);
    void deleteCita(Integer id);
}
