package org.caja.ideal.MedicCRUDApplication.service;

import org.caja.ideal.MedicCRUDApplication.entity.dto.AuthenticationRequest;
import org.caja.ideal.MedicCRUDApplication.entity.dto.AuthenticationResponse;

public interface AuthenticationService {
    AuthenticationResponse login(AuthenticationRequest authentication);
    AuthenticationResponse sign(AuthenticationRequest authentication);
}
