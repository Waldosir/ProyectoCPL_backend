package org.caja.ideal.MedicCRUDApplication.entity.models;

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

    // Motivo/razón de la cita — mapeado al JSON como "reason-visit"
    @Column(name = "reason_visit")
    @JsonProperty("reason-visit")
    private String reasonVisit;

    /**
     * Fin de la consulta (fechaYHora + 1 hora)
     */
    public LocalDateTime getFin() {
        return fechaYHora != null ? fechaYHora.plusHours(1) : null;
    }

    // Explicit getters/setters used by services
    public LocalDateTime getFechaYHora() {
        return this.fechaYHora;
    }

    public void setFechaYHora(LocalDateTime fechaYHora) {
        this.fechaYHora = fechaYHora;
    }

    public Integer getPacienteId() {
        return this.pacienteId;
    }

    public Integer getMedicoId() {
        return this.medicoId;
    }

    public String getReasonVisit() {
        return this.reasonVisit;
    }

    public void setPacienteId(Integer pacienteId) {
        this.pacienteId = pacienteId;
    }

    public void setMedicoId(Integer medicoId) {
        this.medicoId = medicoId;
    }

    public void setReasonVisit(String reasonVisit) {
        this.reasonVisit = reasonVisit;
    }
}
