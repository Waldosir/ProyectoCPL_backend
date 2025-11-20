package org.caja.ideal.shoppingcart.entity.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Entity
@Table(name = "pacientes")
public class Paciente extends Persona {
    // Campos específicos de Paciente se pueden agregar aquí en el futuro
}
