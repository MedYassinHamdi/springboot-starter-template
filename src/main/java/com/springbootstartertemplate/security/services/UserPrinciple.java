package com.springbootstartertemplate.security.services;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.springbootstartertemplate.model.User;

public class UserPrinciple implements UserDetails {

    private static final long serialVersionUID = 1L;

    private final Long id;
    private final String email;
    private final String firstName;
    private final String lastName;

    /**
     * Instance field (NOT static) — avoids the thread-safety bug in the original COMGC template
     * where a static field caused one user's language to overwrite another's under concurrent requests.
     */
    private String userLanguage;

    @JsonIgnore
    private final String password;

    private final Collection<? extends GrantedAuthority> authorities;

    public UserPrinciple(Long id, String email, String firstName, String lastName,
                         String password, String userLanguage,
                         Collection<? extends GrantedAuthority> authorities) {
        this.id = id;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
        this.userLanguage = userLanguage;
        this.authorities = authorities;
    }

    /**
     * Factory method that maps a User entity to a UserPrinciple.
     * Authority format: ROLE_{role} (e.g. ROLE_ADMIN, ROLE_USER).
     * TODO: Extend to map multiple roles when User.roles collection is added.
     */
    public static UserPrinciple build(User user) {
        String role = user.getRole() != null ? user.getRole() : "USER";
        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + role));
        return new UserPrinciple(
                user.getId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getPassword(),
                "fr",
                authorities
        );
    }

    public Long getId()            { return id; }
    public String getEmail()       { return email; }
    public String getFirstName()   { return firstName; }
    public String getLastName()    { return lastName; }
    public String getUserLanguage(){ return userLanguage; }
    public void setUserLanguage(String userLanguage) { this.userLanguage = userLanguage; }

    @Override public String getUsername()  { return email; }
    @Override public String getPassword()  { return password; }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() { return authorities; }

    @Override public boolean isAccountNonExpired()     { return true; }
    @Override public boolean isAccountNonLocked()      { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled()               { return true; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return Objects.equals(id, ((UserPrinciple) o).id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
