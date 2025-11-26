package org.caja.ideal.MedicCRUDApplication.service.impl;

import org.caja.ideal.MedicCRUDApplication.entity.models.Cita;
import org.caja.ideal.MedicCRUDApplication.repository.ICitaRepository;
import org.caja.ideal.MedicCRUDApplication.repository.IMedicoRepository;
import org.caja.ideal.MedicCRUDApplication.repository.IPacienteRepository;
import org.caja.ideal.MedicCRUDApplication.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CitaServiceImpl implements CitaService {

    @Autowired
    private ICitaRepository citaRepository;

    @Autowired
    private IPacienteRepository pacienteRepository;

    @Autowired
    private IMedicoRepository medicoRepository;

    @Override
    public Cita createCita(Cita cita) {
        // verificar que paciente y medico existan
        if (cita.getPacienteId() == null) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST, "pacienteId es requerido");
        }
        if (cita.getMedicoId() == null) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST, "medicoId es requerido");
        }
        if (!pacienteRepository.existsById(cita.getPacienteId())) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "Paciente no encontrado");
        }
        if (!medicoRepository.existsById(cita.getMedicoId())) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND, "Medico no encontrado");
        }

        // comprobar solapamientos: una cita dura 1 hora
        LocalDateTime start = cita.getFechaYHora();
        if (start == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "fechaYHora es requerida");
        }
        // la fecha no puede ser pasada
        if (start.isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "fechaYHora no puede ser una fecha pasada");
        }
        LocalDateTime end = start.plusHours(1);

        // buscamos candidatos en un rango amplio (start -1h, end +1h) y luego comprobamos overlap exacto
        LocalDateTime windowStart = start.minusHours(1);
        LocalDateTime windowEnd = end.plusHours(1);

        List<Cita> medicoCandidates = citaRepository.findByMedicoIdAndFechaYHoraBetween(cita.getMedicoId(), windowStart, windowEnd);
        for (Cita existing : medicoCandidates) {
            LocalDateTime es = existing.getFechaYHora();
            LocalDateTime ee = es.plusHours(1);
            // overlap if existing.start < new.end && existing.end > new.start
            if (es.isBefore(end) && ee.isAfter(start)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "El médico ya tiene una cita en ese intervalo");
            }
        }

        List<Cita> pacienteCandidates = citaRepository.findByPacienteIdAndFechaYHoraBetween(cita.getPacienteId(), windowStart, windowEnd);
        for (Cita existing : pacienteCandidates) {
            LocalDateTime es = existing.getFechaYHora();
            LocalDateTime ee = es.plusHours(1);
            if (es.isBefore(end) && ee.isAfter(start)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "El paciente ya tiene una cita en ese intervalo");
            }
        }

        return citaRepository.save(cita);
    }

    @Override
    public List<Cita> getAllCitas() {
        return citaRepository.findAll();
    }

    @Override
    public List<Cita> getCitasByPaciente(Integer pacienteId) {
        return citaRepository.findByPacienteId(pacienteId);
    }

    @Override
    public Cita getOneCita(Integer id) {
        Optional<Cita> optional = citaRepository.findById(id);
        if (optional.isPresent()) {
            return optional.get();
        }
        throw new RuntimeException("Cita not found");
    }

    @Override
    public Cita updateCita(Integer id, Cita cita) {
        Optional<Cita> optional = citaRepository.findById(id);
        if (optional.isPresent()) {
            Cita existing = optional.get();
            if (cita.getFechaYHora() != null) {
                LocalDateTime newStart = cita.getFechaYHora();
                if (newStart.isBefore(LocalDateTime.now())) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "fechaYHora no puede ser una fecha pasada");
                }
                existing.setFechaYHora(newStart);
            }
            existing.setPacienteId(cita.getPacienteId());
            existing.setMedicoId(cita.getMedicoId());
            // actualizar motivo si viene en la petición
            if (cita.getReasonVisit() != null) {
                existing.setReasonVisit(cita.getReasonVisit());
            }
            return citaRepository.save(existing);
        }
        throw new RuntimeException("Cita not found");
    }

    @Override
    public void deleteCita(Integer id) {
        citaRepository.deleteById(id);
    }
}
