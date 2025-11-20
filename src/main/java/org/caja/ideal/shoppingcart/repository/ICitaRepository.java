package org.caja.ideal.shoppingcart.repository;

import org.caja.ideal.shoppingcart.entity.models.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICitaRepository extends JpaRepository<Cita, Integer> {
	java.util.List<Cita> findByMedicoIdAndFechaYHoraBetween(Integer medicoId, java.time.LocalDateTime start, java.time.LocalDateTime end);
	java.util.List<Cita> findByPacienteIdAndFechaYHoraBetween(Integer pacienteId, java.time.LocalDateTime start, java.time.LocalDateTime end);
}
