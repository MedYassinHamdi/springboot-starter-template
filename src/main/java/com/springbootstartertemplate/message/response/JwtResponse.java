package com.springbootstartertemplate.message.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponse {

    private String token;
    private final String type = "Bearer";
    private String email;
    private String firstName;
    private String lastName;
    private String userLanguage;
    private List<String> authorities;
}
