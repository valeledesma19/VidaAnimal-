package com.vidaanimal.vidaanimal_backend.controller;

import com.vidaanimal.vidaanimal_backend.dto.LoginRequest;
import com.vidaanimal.vidaanimal_backend.dto.LoginResponse;
import com.vidaanimal.vidaanimal_backend.dto.RegistroRequest;
import com.vidaanimal.vidaanimal_backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final String COOKIE_TOKEN = "token";

    private final AuthService authService;
    private final boolean cookieSegura;

    public AuthController(AuthService authService,
                          @Value("${app.cookie.secure:false}") boolean cookieSegura) {
        this.authService = authService;
        this.cookieSegura = cookieSegura;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@Valid @RequestBody LoginRequest request) {
        return conCookie(authService.login(request));
    }

    @PostMapping("/registro")
    public ResponseEntity<Map<String, String>> registro(@Valid @RequestBody RegistroRequest request) {
        return conCookie(authService.registro(request));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        ResponseCookie borrar = cookie("", Duration.ZERO);
        return ResponseEntity.noContent()
                .header(HttpHeaders.SET_COOKIE, borrar.toString())
                .build();
    }

    private ResponseEntity<Map<String, String>> conCookie(LoginResponse respuesta) {
        ResponseCookie cookie = cookie(respuesta.getToken(), Duration.ofHours(8));
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(Map.of("rol", respuesta.getRol()));
    }

    private ResponseCookie cookie(String valor, Duration duracion) {
        return ResponseCookie.from(COOKIE_TOKEN, valor)
                .httpOnly(true)
                .secure(cookieSegura)
                .sameSite("Strict")
                .path("/")
                .maxAge(duracion)
                .build();
    }
}