package org.password;

import org.password.dto.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * author: user,
 * date: 15.03.2026
 */
public class RegisterService {
    private final List<User> users;

    public RegisterService() {
        this.users = new ArrayList<>();
    }

    public String registerUser(String login){
        System.out.println("LOG:Registering...");

        User newUser = new User(login);

        System.out.println("LOG:IsContainsUser?");
        if(isContainsNewUser(newUser)){
            System.out.println("LOG ERROR: User already exist");
            throw new IllegalArgumentException(
                    String.format(
                            "User with login %s is already exist", newUser.getLogin()
                    )
            );
        }
        System.out.println("LOG:Adding new user");
        users.add(newUser);

        System.out.println("LOG:Returning password...");
        System.out.println("LOG:List is " + users);
        return newUser.getPassword();
    }
    private boolean isContainsNewUser(User newUser){
        for (User user : users) {
            if(Objects.equals(user.getLogin(), newUser.getLogin())){
                return true;
            }
        }
        return false;
    }

    public User loginUser(String login, String password){
        System.out.println("LOG:Logging in");
        for (User user : users) {
            if(Objects.equals(user.getLogin(), login) && Objects.equals(user.getPassword(), password)){
                System.out.println("LOG:User is found");
                return user;
            }
        }
        System.out.println("LOG ERROR:User do not exist");

        throw new UserNotFoundException(
                String.format(
                        "User with login %s, and password %s not found", login, password
                )
        );
    }
}
