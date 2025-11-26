package org.caja.ideal.MedicCRUDApplication.entity.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Entity
@Table(name = "medicos")
public class Medico extends Persona {
    private String especialidad;

    // Constructor de conveniencia
    public Medico(String nombre, String apellidoPaterno, String apellidoMaterno, String correo, String telefono, String especialidad) {
        super(null, nombre, apellidoPaterno, apellidoMaterno, correo, telefono);
        this.especialidad = especialidad;
    }

    public Medico(Integer id, String nombre, String apellidoPaterno, String apellidoMaterno, String correo, String telefono, String especialidad) {
        super(id, nombre, apellidoPaterno, apellidoMaterno, correo, telefono);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
