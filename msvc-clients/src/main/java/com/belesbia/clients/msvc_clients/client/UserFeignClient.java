package com.belesbia.clients.msvc_clients.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.belesbia.clients.msvc_clients.model.User;

import java.util.List;

@FeignClient(name = "msvc-users")
public interface UserFeignClient {

    @GetMapping("/api/users")
    List<User> findAll();

    @GetMapping("/api/users/{id}")
    User findById(@PathVariable Long id);
}
