package org.caja.ideal.MedicCRUDApplication.service;

import java.util.List;

import org.caja.ideal.MedicCRUDApplication.entity.models.Medico;
import org.springframework.stereotype.Service;

@Service
public interface MedicoService {
    Medico createMedico(Medico medico);
    List<Medico> getAllMedicos();
    Medico getOneMedico(Integer id);
    Medico updateMedico(Integer id, Medico medico);
    void deleteMedico(Integer id);
}
