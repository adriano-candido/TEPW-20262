package br.edu.christus.seguranca.controller;

import br.edu.christus.seguranca.domain.dto.BookDTO;
import br.edu.christus.seguranca.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    @Autowired
    private BookService service;

    @Operation(summary = "Sorteia um livro em domínio público | Basic Auth (e-mail e senha)", tags = "Book")
    @ApiResponse(responseCode = "200", description = "Livro retornado com sucesso")
    @ApiResponse(responseCode = "401", description = "Credenciais ausentes ou inválidas")
    @SecurityRequirement(name = "basic")
    @GetMapping("/basic")
    public BookDTO randomWithBasic() {
        return service.random();
    }

    @Operation(summary = "Sorteia um livro em domínio público | API Key no header X-API-KEY", tags = "Book")
    @ApiResponse(responseCode = "200", description = "Livro retornado com sucesso")
    @ApiResponse(responseCode = "401", description = "Chave ausente ou inválida")
    @SecurityRequirement(name = "apiKey")
    @GetMapping("/api-key")
    public BookDTO randomWithApiKey() {
        return service.random();
    }
}
