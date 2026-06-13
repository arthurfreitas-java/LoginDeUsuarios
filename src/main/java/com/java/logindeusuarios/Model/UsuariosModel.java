package com.java.logindeusuarios.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "TbUsuarios")
@Getter
@Setter
@NoArgsConstructor
public class UsuariosModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;
    String name;
    String email;
    String password;
}
