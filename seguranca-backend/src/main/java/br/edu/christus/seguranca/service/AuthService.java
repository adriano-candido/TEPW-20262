package br.edu.christus.seguranca.service;

import br.edu.christus.seguranca.domain.dto.LoginDTO;
import br.edu.christus.seguranca.domain.dto.TokenDTO;
import br.edu.christus.seguranca.repository.UserRepository;
import br.edu.christus.seguranca.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtService jwtService;

    public TokenDTO login(LoginDTO dto) {
        var user = repository.findByEmail(dto.email())
                .filter(u -> encoder.matches(dto.password(), u.getPassword()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                        "E-mail ou senha inválidos"));

        return new TokenDTO(jwtService.generate(user));
    }
}
