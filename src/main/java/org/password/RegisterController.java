package org.password;

import org.eclipse.jetty.http.HttpStatus;

import static spark.Spark.*;

/**
 * author: user,
 * date: 15.03.2026
 */

public class RegisterController {
    public static void main(String[] args) {
        port(8080);

        RegisterService registerService = new RegisterService();

        System.out.println("Starting program");

        //http://localhost:8080/register/oleksandr
        post("/register/:login", ((request, response) -> {
            System.out.println("LOG: Called register");
            try{
                return registerService.registerUser(request.params(":login"));
            }
            catch (IllegalArgumentException ex){
                System.out.println("LOG ERROR: ERROR");
                response.status(400);
                return "User already exist";
            }
        })
        );

        //http://localhost:8080/logIn/oleksandr/12345
        post("/logIn/:login/:password", ((request, response) -> {
            System.out.println("LOG:Called log in");
            try{
                return registerService.loginUser(request.params(":login"), request.params(":password"));
            }
            catch (UserNotFoundException ex){
                System.out.println("LOG ERROR: ERROR");
                response.status(404);
                return "User not found";
            }
        })
        );
    }
}