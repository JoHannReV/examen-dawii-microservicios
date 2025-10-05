package com.belesbia.clients.msvc_clients.model;

import lombok.Data;
import java.util.Date;

@Data
public class User {
    private Long id;
    private String dni;
    private String nombres;
    private String apellidos;
    private Date nacimiento;
    private int port;
}