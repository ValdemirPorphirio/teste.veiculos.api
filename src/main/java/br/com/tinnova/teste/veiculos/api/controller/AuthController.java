package br.com.tinnova.teste.veiculos.api.controller;

import br.com.tinnova.teste.veiculos.api.controller.auth.LoginRequest;
import br.com.tinnova.teste.veiculos.api.controller.auth.LoginResponse;
import br.com.tinnova.teste.veiculos.infrastructure.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        if ("admin".equals(request.login()) && "admin123".equals(request.senha())) {
            return new LoginResponse(
                    jwtService.gerarToken(
                            request.login(),
                            List.of("ROLE_ADMIN")
                    )
            );
        }

        if ("user".equals(request.login()) && "user123".equals(request.senha())) {
            return new LoginResponse(
                    jwtService.gerarToken(
                            request.login(),
                            List.of("ROLE_USER")
                    )
            );
        }

        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais inválidas");
    }
}