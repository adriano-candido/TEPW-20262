package br.edu.christus.seguranca.domain.dto;

import br.edu.christus.seguranca.domain.model.Role;
import lombok.Data;

@Data
public class UserLowDTO {
    private Long id;
    private String name;
    private String email;
    private Role role;
}
