package br.edu.christus.seguranca.controller;

import br.edu.christus.seguranca.domain.dto.UserDTO;
import br.edu.christus.seguranca.domain.dto.UserLowDTO;
import br.edu.christus.seguranca.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@SecurityRequirement(name = "jwt")
@ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado")
@ApiResponse(responseCode = "403", description = "Papel sem permissão para a rota")
public class UserController {

    @Autowired
    private UserService service;

    @Operation(summary = "Cadastra um usuário | role: [BIBLIOTECARIO]", tags = "User")
    @ApiResponse(responseCode = "200", description = "Usuário cadastrado com sucesso")
    @ApiResponse(responseCode = "409", description = "E-mail já existe!")
    @PreAuthorize("hasRole('BIBLIOTECARIO')")
    @PostMapping
    public UserLowDTO create(@RequestBody UserDTO user) {
        return service.create(user);
    }

    @Operation(summary = "Atualiza um usuário | role: [BIBLIOTECARIO]", tags = "User")
    @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @PreAuthorize("hasRole('BIBLIOTECARIO')")
    @PutMapping("/{id}")
    public UserLowDTO update(@PathVariable("id") Long id, @RequestBody UserDTO user) {
        return service.update(id, user);
    }

    @Operation(summary = "Lista os usuários | role: [PROFESSOR, BIBLIOTECARIO]", tags = "User")
    @ApiResponse(responseCode = "200", description = "Usuários retornados com sucesso")
    @PreAuthorize("hasAnyRole('PROFESSOR', 'BIBLIOTECARIO')")
    @GetMapping
    public List<UserLowDTO> findAll() {
        return service.findUsers();
    }

    @Operation(summary = "Retorna um usuário pelo id | role: [PROFESSOR, BIBLIOTECARIO]", tags = "User")
    @ApiResponse(responseCode = "200", description = "Usuário retornado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @PreAuthorize("hasAnyRole('PROFESSOR', 'BIBLIOTECARIO')")
    @GetMapping("/{id}")
    public UserLowDTO findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }

    @Operation(summary = "Retorna os dados de quem está logado | role: [ALUNO, PROFESSOR, BIBLIOTECARIO]", tags = "User")
    @ApiResponse(responseCode = "200", description = "Usuário retornado com sucesso")
    @GetMapping("/me")
    public UserLowDTO me(Authentication authentication) {
        return service.findByEmail(authentication.getName());
    }

    @Operation(summary = "Remove um usuário | role: [BIBLIOTECARIO]", tags = "User")
    @ApiResponse(responseCode = "200", description = "Usuário deletado com sucesso")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @PreAuthorize("hasRole('BIBLIOTECARIO')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        service.delete(id);
    }
}
