package br.edu.christus.seguranca.service;

import br.edu.christus.seguranca.domain.dto.UserDTO;
import br.edu.christus.seguranca.domain.dto.UserLowDTO;
import br.edu.christus.seguranca.domain.model.User;
import br.edu.christus.seguranca.repository.UserRepository;
import br.edu.christus.seguranca.util.MapperUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder encoder;

    public UserLowDTO create(UserDTO dto) {
        if (repository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "O e-mail já está registrado !");
        }

        var entity = MapperUtil.parseObject(dto, User.class);
        entity.setPassword(encoder.encode(dto.getPassword()));
        return MapperUtil.parseObject(repository.save(entity), UserLowDTO.class);
    }

    public UserLowDTO update(Long id, UserDTO dto) {
        var entity = findEntity(id);
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setRole(dto.getRole());
        if (dto.getPassword() != null) {
            entity.setPassword(encoder.encode(dto.getPassword()));
        }
        return MapperUtil.parseObject(repository.save(entity), UserLowDTO.class);
    }

    public List<UserLowDTO> findUsers() {
        return MapperUtil.parseListObjects(repository.findAll(), UserLowDTO.class);
    }

    public UserLowDTO findById(Long id) {
        return MapperUtil.parseObject(findEntity(id), UserLowDTO.class);
    }

    public UserLowDTO findByEmail(String email) {
        return repository.findByEmail(email)
                .map(user -> MapperUtil.parseObject(user, UserLowDTO.class))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Usuário não encontrado"));
    }

    public void delete(Long id) {
        repository.delete(findEntity(id));
    }

    private User findEntity(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Usuário não encontrado"));
    }
}
