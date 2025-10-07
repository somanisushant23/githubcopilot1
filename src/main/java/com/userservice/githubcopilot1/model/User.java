package com.userservice.githubcopilot1.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The `User` class represents a user entity with basic attributes such as ID, email, and name.
 * It is a simple data model class that uses Lombok annotations to reduce boilerplate code.
 *
 * Annotations:
 * - `@Data`: Generates getters, setters, `toString()`, `equals()`, and `hashCode()` methods.
 * - `@Builder`: Provides a builder pattern implementation for creating `User` objects.
 * - `@NoArgsConstructor`: Generates a no-argument constructor.
 * - `@AllArgsConstructor`: Generates a constructor with all fields as arguments.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Long id;
    private String email;
    private String name;
}

