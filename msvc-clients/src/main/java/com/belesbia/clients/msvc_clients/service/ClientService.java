package com.belesbia.clients.msvc_clients.service;

import java.util.Random;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import com.belesbia.clients.msvc_clients.client.UserFeignClient;
import com.belesbia.clients.msvc_clients.model.Client;

@Service
public class ClientService {

    
    private final UserFeignClient userFeignClient;
    private final Random random = new Random();

    public ClientService(UserFeignClient userFeignClient) {
        this.userFeignClient = userFeignClient;
    }

    public List<Client> findAll() {
        return userFeignClient.findAll().stream()
                .map(u -> new Client(
                        u.getId(),
                        u.getDni(),
                        u.getNombres(),
                        u.getApellidos(),
                        (u.getNombres() + "." + u.getApellidos()).toLowerCase(),
                        "pass" + (1000 + random.nextInt(9000))
                ))
                .collect(Collectors.toList());
    }
}
