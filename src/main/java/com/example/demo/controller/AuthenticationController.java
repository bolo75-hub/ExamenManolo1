package com.example.demo.controller;

import com.example.demo.domain.User;
import com.example.demo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Crucial: permite que la web de JavaScript conecte sin bloqueos de seguridad (CORS)
public class AuthenticationController {

    private final UserRepository userRepository;

    // El constructor inyecta automáticamente tu UserRepository para poder buscar en la base de datos
    public AuthenticationController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ==========================================
    // 1. ENDPOINT DE LOGIN (Inicio de sesión)
    // ==========================================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String name = credentials.get("name");
        String password = credentials.get("password");

        // Buscamos al usuario usando el método findByName de tu repositorio
        Optional<User> userOpt = userRepository.findByName(name);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // Comprobamos si la contraseña coincide con la de tu clase User
            if (user.getPassword().equals(password)) {
                // Si todo es correcto, devolvemos un OK (200) con los datos clave del usuario
                return ResponseEntity.ok(Map.of(
                    "id", user.getId(),
                    "name", user.getName(),
                    "balance", user.getBalance(),
                    "isVIP", user.isVIP(),
                    "email", user.getEmail(),
                    "message", "Login correcto"
                ));
            }
        }
        // Si no existe o la contraseña está mal, devolvemos No Autorizado (401)
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Usuario o contraseña incorrectos"));
    }

    // ==========================================
    // 2. CRUD: OBTENER TODOS LOS USUARIOS
    // ==========================================
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    // ==========================================
    // 3. CRUD: CREAR / REGISTRAR NUEVO USUARIO
    // ==========================================
    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody User user) {
        if (userRepository.findByName(user.getName()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "El nombre de usuario ya existe"));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(userRepository.save(user));
    }

    // ==========================================
    // 4. CRUD: ELIMINAR UN USUARIO POR ID
    // ==========================================
    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        if (!userRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Usuario no encontrado"));
        }
        userRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Usuario eliminado correctamente"));
    }
}