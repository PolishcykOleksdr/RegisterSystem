package org.password.dto;

import lombok.Data;
import org.password.PasswordGenerator;

/**
 * author: user,
 * date: 15.03.2026
 */

@Data
public class User {
    private String login;
    private String password;

    public User(String login) {
        this.login = login;
        int PASSWORD_LENGTH = 10;
        this.password = PasswordGenerator.generatePassword(PASSWORD_LENGTH);
    }
}
