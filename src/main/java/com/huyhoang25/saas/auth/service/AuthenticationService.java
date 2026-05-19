package com.huyhoang25.saas.auth.service;

import com.huyhoang25.saas.auth.request.LoginRequest;
import com.huyhoang25.saas.auth.response.LoginResponse;

public interface AuthenticationService {
    LoginResponse login(final LoginRequest request);
}
