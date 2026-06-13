package com.java.logindeusuarios.Controller;

import com.java.logindeusuarios.Dto.UsuarioDtoRequest;
import com.java.logindeusuarios.Dto.UsuarioDtoResponse;
import com.java.logindeusuarios.Service.UsuarioService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/usuario")
@AllArgsConstructor
public class UsuarioController {
    UsuarioService service;
    @PostMapping
    public ResponseEntity<UsuarioDtoResponse> postUsuario(@RequestBody @Valid UsuarioDtoRequest dto) {
        return ResponseEntity.ok(service.postUsuario(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDtoResponse> getUsuario(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getUsuario(id));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDtoResponse>> getTodosUsuarios() {
        return ResponseEntity.ok(service.getUsuarios());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDtoResponse> putUsuario(@RequestBody @Valid UsuarioDtoRequest dto, @PathVariable UUID id) {
        return ResponseEntity.ok(service.putUsuario(dto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUsuario(@PathVariable UUID id) {
        service.deleteUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
