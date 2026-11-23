package br.edu.christus.seguranca.controller;

import br.edu.christus.seguranca.domain.dto.LoginDTO;
import br.edu.christus.seguranca.domain.dto.TokenDTO;
import br.edu.christus.seguranca.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @Operation(summary = "Autentica com e-mail e senha e devolve o JWT | rota pública", tags = "Auth")
    @ApiResponse(responseCode = "200", description = "Token gerado com sucesso")
    @ApiResponse(responseCode = "401", description = "E-mail ou senha inválidos")
    @PostMapping("/login")
    public TokenDTO login(@RequestBody LoginDTO dto) {
        return service.login(dto);
    }
}
