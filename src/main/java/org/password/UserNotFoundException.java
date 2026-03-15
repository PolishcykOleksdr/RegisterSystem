package org.password;

/**
 * author: user,
 * date: 15.03.2026
 */
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super(message);
    }
}
