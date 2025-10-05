package com.belesbia.clients.msvc_clients.controller;

import com.belesbia.clients.msvc_clients.model.Client;
import com.belesbia.clients.msvc_clients.service.ClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public List<Client> list() {
        return clientService.findAll();
    }
}
