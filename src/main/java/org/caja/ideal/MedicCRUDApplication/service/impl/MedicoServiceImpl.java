package org.caja.ideal.MedicCRUDApplication.service.impl;

import org.caja.ideal.MedicCRUDApplication.entity.models.Medico;
import org.caja.ideal.MedicCRUDApplication.repository.IMedicoRepository;
import org.caja.ideal.MedicCRUDApplication.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoServiceImpl implements MedicoService {
    @Autowired
    private IMedicoRepository medicoRepository;

    @Override
    public Medico createMedico(Medico medico) {
        return medicoRepository.save(medico);
    }

    @Override
    public List<Medico> getAllMedicos() {
        return medicoRepository.findAll();
    }

    @Override
    public Medico updateMedico(Integer id, Medico medico) {
        Optional<Medico> optionalMedico = medicoRepository.findById(id);
        if (optionalMedico.isPresent()) {
            Medico existingMedico = optionalMedico.get();
            existingMedico.setNombre(medico.getNombre());
            existingMedico.setApellidoPaterno(medico.getApellidoPaterno());
            existingMedico.setApellidoMaterno(medico.getApellidoMaterno());
            existingMedico.setCorreo(medico.getCorreo());
            existingMedico.setTelefono(medico.getTelefono());
            existingMedico.setEspecialidad(medico.getEspecialidad());
            return medicoRepository.save(existingMedico);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Medico not found");
        }
    }

    @Override
    public void deleteMedico(Integer id) {
        medicoRepository.deleteById(id);
    }

    @Override
    public Medico getOneMedico(Integer id) {
        Optional<Medico> optionalMedico = medicoRepository.findById(id);
        if (optionalMedico.isPresent()) {
            return optionalMedico.get();
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Medico not found");
        }
    }
}
