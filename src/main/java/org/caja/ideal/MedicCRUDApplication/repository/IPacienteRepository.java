package org.caja.ideal.MedicCRUDApplication.repository;

import org.caja.ideal.MedicCRUDApplication.entity.models.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPacienteRepository extends JpaRepository<Paciente, Integer> {
	boolean existsByCurp(String curp);
	java.util.Optional<Paciente> findByCurp(String curp);
}
