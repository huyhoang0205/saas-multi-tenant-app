package com.huyhoang25.saas.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.huyhoang25.saas.auth.request.LoginRequest;
import com.huyhoang25.saas.auth.response.LoginResponse;
import com.huyhoang25.saas.auth.service.AuthenticationService;
import com.huyhoang25.saas.request.RegisterTenantRequest;
import com.huyhoang25.saas.service.TenantService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication API")
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    private final TenantService tenantService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody final LoginRequest request) {
        final LoginResponse response = this.authenticationService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(
            @Valid @RequestBody final RegisterTenantRequest request) {
        this.tenantService.registerTenant(request);
        return ResponseEntity.ok().build();
    }
}
