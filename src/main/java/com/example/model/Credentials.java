package com.example.model;

import lombok.Data;

/**
 * Pojo to store user and password information
 *
 * @author julianwalter
 */
@Data
public class Credentials {
    private String username;
    private String password;
}