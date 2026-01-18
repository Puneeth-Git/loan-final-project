package com.fintech.loan.los.service;

import com.fintech.loan.los.dto.LoginRequestDto;
import com.fintech.loan.los.dto.UserRegistrationRequestDto;
import com.fintech.loan.los.dto.AuthResponseDto;

public interface AuthService {
    AuthResponseDto login(LoginRequestDto request);

    void registerUser(UserRegistrationRequestDto request);  // new method
}
