package org.caja.ideal.shoppingcart.repository;

import org.caja.ideal.shoppingcart.entity.models.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMedicoRepository extends JpaRepository<Medico, Integer> {
}
