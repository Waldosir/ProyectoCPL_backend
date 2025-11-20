package org.caja.ideal.shoppingcart.repository;

import org.caja.ideal.shoppingcart.entity.models.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPacienteRepository extends JpaRepository<Paciente, Integer> {
}
