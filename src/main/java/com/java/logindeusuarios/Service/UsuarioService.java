package com.java.logindeusuarios.Service;

import com.java.logindeusuarios.Dto.UsuarioDtoRequest;
import com.java.logindeusuarios.Dto.UsuarioDtoResponse;
import com.java.logindeusuarios.Model.UsuariosModel;
import com.java.logindeusuarios.Repository.UsuariosRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@AllArgsConstructor
public class UsuarioService {
    UsuariosRepository repository;

    public UsuarioDtoResponse postUsuario(UsuarioDtoRequest dtoRequest) {

        if (repository.findByEmail(dtoRequest.email()) != null) {
           throw new RuntimeException("Usuario não encontrado");
        }

        UsuariosModel usuariosModel = new UsuariosModel();
        usuariosModel.setName(dtoRequest.name());
        usuariosModel.setEmail(dtoRequest.email());
        usuariosModel.setPassword(dtoRequest.password());

        usuariosModel = repository.save(usuariosModel);

        return new UsuarioDtoResponse(usuariosModel.getId(), usuariosModel.getName());
    }

    public UsuarioDtoResponse getUsuario(UUID id) {
        Optional<UsuariosModel> usuario = repository.findById(id);

        if (usuario.isEmpty()) {
           throw new RuntimeException("Usuario nao encontrado");
        }

        return new UsuarioDtoResponse(usuario.get().getId(), usuario.get().getName());
    }

    public List<UsuarioDtoResponse> getUsuarios() {
        return repository.findAll().stream().map(usuario -> new UsuarioDtoResponse(usuario.getId(), usuario.getName())).toList();
    }

    public UsuarioDtoResponse putUsuario(UsuarioDtoRequest dtoRequest, UUID id) {
        Optional<UsuariosModel> usuario = repository.findById(id);

        if (usuario.isEmpty()) {
           throw new RuntimeException("Usuario nao encontrado");
        }

        usuario.get().setName(dtoRequest.name());
        usuario.get().setEmail(dtoRequest.email());

        repository.save(usuario.get());

        return new UsuarioDtoResponse(usuario.get().getId(), usuario.get().getName());

    }

    public void deleteUsuario(UUID id) {
       repository.deleteById(id);
    }
}
