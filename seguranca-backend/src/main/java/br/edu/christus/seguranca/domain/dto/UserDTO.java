package br.edu.christus.seguranca.domain.dto;

import br.edu.christus.seguranca.domain.model.Role;
import lombok.Data;

@Data
public class UserDTO {
    private String name;
    private String email;
    private String password;
    private Role role;
}
