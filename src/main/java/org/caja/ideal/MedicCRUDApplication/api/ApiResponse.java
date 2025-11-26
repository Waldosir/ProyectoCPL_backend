package org.caja.ideal.MedicCRUDApplication.api;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.io.Serial;
import java.io.Serializable;
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse implements Serializable { //PLANTILLA PARA RESPUESTAS API
    @Serial
    private static final long serialVersionUID = 1L;
    private String message; //MENSAJE DE RESPUESTA
    private int code; //CÓDIGO DE RESPUESTA
    private HttpStatus http; //ESTADO HTTP
}
