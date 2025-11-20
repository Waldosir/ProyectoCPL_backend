package org.caja.ideal.shoppingcart.service;

import org.caja.ideal.shoppingcart.entity.models.Medico;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public interface MedicoService {
    Medico createMedico(Medico medico);
    List<Medico> getAllMedicos();
    Medico getOneMedico(Integer id);
    Medico updateMedico(Integer id, Medico medico);
    void deleteMedico(Integer id);
}
