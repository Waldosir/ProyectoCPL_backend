package org.caja.ideal.MedicCRUDApplication.entity.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Entity
@Table(name = "pacientes")
public class Paciente extends Persona {
    // CURP del paciente. Se requiere que tenga exactamente 18 caracteres alfanuméricos (mayúsculas).
    @Column(name = "curp", unique = true, nullable = false, length = 18)
    @JsonProperty("curp")
    @JsonAlias({"CURP", "Curp"})
    @Size(min = 18, max = 18, message = "CURP debe tener exactamente 18 caracteres")
    // Allow letters in either case; service will normalize to uppercase before saving
    @Pattern(regexp = "^[A-Za-z0-9]{18}$", message = "CURP debe contener sólo letras y dígitos (18 caracteres)")
    private String curp;

    // Explicit getter/setter for CURP to ensure service code can call them even if Lombok processing fails
    public String getCurp() {
        return this.curp;
    }

    public void setCurp(String curp) {
        this.curp = curp;
    }
}
