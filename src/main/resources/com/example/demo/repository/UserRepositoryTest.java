package com.example.demo.repository;

import static org.assertj.core.api.Assertions.assertThat;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import com.example.demo.domain.User;

@DataJpaTest // <--- Esto ahora funcionará perfecto gracias a que añadimos H2 en el pom
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSaveAndFindUser() {
        // 1. Arrange: Crear el objeto usuario
        User user = new User();
        user.setName("John Doe");
        user.setEmail("john@example.com");

        // 2. Act: Guardarlo en la base de datos de prueba
        User savedUser = userRepository.save(user);

        // 3. Assert: Comprobar que se ha guardado correctamente
        Optional<User> foundUser = userRepository.findById(savedUser.getId());
        
        assertThat(foundUser).isPresent();
        assertThat(foundUser.get().getName()).isEqualTo("John Doe");
    }
}