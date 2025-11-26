package org.caja.ideal.MedicCRUDApplication.repository;

import org.caja.ideal.MedicCRUDApplication.entity.models.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMedicoRepository extends JpaRepository<Medico, Integer> {
}
