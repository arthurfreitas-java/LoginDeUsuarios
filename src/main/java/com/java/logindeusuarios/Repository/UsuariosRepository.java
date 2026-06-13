package com.java.logindeusuarios.Repository;

import com.java.logindeusuarios.Model.UsuariosModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UsuariosRepository extends JpaRepository<UsuariosModel, UUID> {
    UsuariosModel findByEmail(String email);
}
