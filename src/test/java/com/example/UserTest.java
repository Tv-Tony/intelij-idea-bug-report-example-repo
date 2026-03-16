package com.example;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.Test;
import generated.User;

public class UserTest {

    @Test
    public void shouldCreateUserWithCorrectData() {
        // 1. Arrange: Use standard setters (non-chainable)
        User user = new User();
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setEmail("john.doe@example.com");
        user.setAge(30);

        // 2. Assert: Standard AssertJ fluent assertions
        assertThat(user).isNotNull();

        assertThat(user.getFirstName()).isEqualTo("John");
        assertThat(user.getLastName()).startsWith("D").endsWith("e");
        assertThat(user.getAge()).isGreaterThan(18).isLessThan(100);

        assertThat(user.getEmail())
                .isNotNull()
                .contains("@")
                .isEqualTo("john.doe@example.com");
    }

    @Test
    public void shouldHandleNullEmail() {
        User user = new User();
        user.setFirstName("Jane");
        user.setLastName("Smith");
        user.setAge(25);
        // Email is left null

        assertThat(user.getEmail()).isNull();
    }
}