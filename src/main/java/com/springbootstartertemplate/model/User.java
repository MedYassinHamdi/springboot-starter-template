package com.springbootstartertemplate.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Minimal User stub — extend per project.
 * TODO: Add roles/authorities collection, auditing fields (@CreatedDate etc.) as needed.
 * TODO: Adjust @Table(name, schema) to match your database.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @JsonIgnore
    @Column(nullable = false)
    private String password;

    private String firstName;
    private String lastName;

    /**
     * Single role string for the template (e.g. "ADMIN", "USER").
     * TODO: Replace with a proper roles collection for multi-role support.
     */
    private String role;

    @Column(nullable = false, columnDefinition = "boolean default true")
    private Boolean active = true;
}
