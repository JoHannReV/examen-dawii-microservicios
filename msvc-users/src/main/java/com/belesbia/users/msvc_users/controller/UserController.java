package com.belesbia.users.msvc_users.controller;
import java.util.*;
import static java.util.Calendar.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.belesbia.users.msvc_users.model.User;
@RestController
@RequestMapping("/api/users")
public class UserController {
    @Value("${server.port}")
    private int port;

    private Date date(int y, int m, int d) {
        Calendar c = new GregorianCalendar(y, m - 1, d);
        c.set(HOUR_OF_DAY, 0); c.set(MINUTE, 0); c.set(SECOND, 0); c.set(MILLISECOND, 0);
        return c.getTime();
    }
    @GetMapping
    public List<User> list() {
        return Arrays.asList(
            new User(1L, "12345678", "Pepe", "Santos", date(1990, 1, 10), port),
            new User(2L, "87654321", "Juan", "Perez",  date(1995, 6, 20), port),
            new User(3L, "11223344", "Ana",  "Rojas",  date(2000, 12, 5), port)
        );}
    @GetMapping("/{id}")
    public ResponseEntity<User> detail(@PathVariable Long id) {
        return list().stream()
                .filter(u -> Objects.equals(u.getId(), id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
