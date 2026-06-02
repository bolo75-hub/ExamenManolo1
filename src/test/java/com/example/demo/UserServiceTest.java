package com.example.demo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

import com.example.demo.domain.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserServiceImpl;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(UserServiceImpl.class) // Importa tu servicio para poder testearlo aquí
public class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserServiceImpl userService;

    @Test
    void testUserService_GetUser_ShouldReturnCorrectUser_WhenUserExists() {
        // Arrange
        User user = new User();
        user.setName("Service Tester");
        user.setEmail("service.tester@example.com");
        User savedUser = userRepository.save(user);

        // Act
        User foundUser = userService.getUser(savedUser.getId());

        // Assert
        assertThat(foundUser).isNotNull();
        assertThat(foundUser.getId()).isEqualTo(savedUser.getId());
        assertThat(foundUser.getName()).isEqualTo("Service Tester");
        assertThat(foundUser.getEmail()).isEqualTo("service.tester@example.com");
    }

    @Test
    void testUserService_GetUser_ShouldThrowNoSuchElementException_WhenIdDoesNotExist() {
        // Arrange
        long nonExistingId = 999999L;

        // Act & Assert
        assertThatThrownBy(() -> userService.getUser(nonExistingId))
            .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void testUserService_GetUser_ShouldHandleSpecialCharactersInUserData() {
        // Arrange
        User user = new User();
        user.setName("René López-Ñuñez");
        user.setEmail("rene.lopez@domain.com");
        User savedUser = userRepository.save(user);

        // Act
        User foundUser = userService.getUser(savedUser.getId());

        // Assert
        assertThat(foundUser.getName()).isEqualTo("René López-Ñuñez");
    }

    @Test
    void testUserService_GetUser_ShouldThrowException_WhenIdIsNegative() {
        // Arrange
        long negativeId = -5L;

        // Act & Assert
        assertThatThrownBy(() -> userService.getUser(negativeId))
            .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void testUserService_GetUser_ShouldReturnUpdatedData_AfterDatabaseChange() {
        // Arrange
        User user = new User();
        user.setName("Original Name");
        user.setEmail("original@example.com");
        User savedUser = userRepository.save(user);

        // Modificamos directamente en el repositorio de fondo
        savedUser.setName("Modified Name");
        userRepository.save(savedUser);

        // Act
        User foundUser = userService.getUser(savedUser.getId());

        // Assert
        assertThat(foundUser.getName()).isEqualTo("Modified Name");
    }
}