package org.caja.ideal.shoppingcart.entity.models;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "citas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cita implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "paciente_id", nullable = false)
    @JsonProperty("paciente_id")
    private Integer pacienteId;

    @Column(name = "medico_id", nullable = false)
    @JsonProperty("medico_id")
    private Integer medicoId;

    @Column(name = "fecha_y_hora", nullable = false)
    @JsonProperty("fecha_y_hora")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaYHora;

    /**
     * Fin de la consulta (fechaYHora + 1 hora)
     */
    public LocalDateTime getFin() {
        return fechaYHora != null ? fechaYHora.plusHours(1) : null;
    }
}
