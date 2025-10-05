package com.belesbia.clients.msvc_clients.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    private Long id;
    private String dni;
    private String nombres;
    private String apellidos;
    private String usuario;
    private String contrasenia;
}
