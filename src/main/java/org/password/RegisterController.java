package org.password;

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


        //http://localhost:8080/users
        get("/users", ((request, response) -> {
            System.out.println("LOG:Called log in");
            try{
                return registerService.getAllUsers();
            }
            catch (Exception ex){
                System.out.println("LOG ERROR: ERROR");
                return ex.getMessage();
            }
        }));

        //http://localhost:8080/logIn/oleksandr/12345
        get("/logIn/:login/:password", ((request, response) -> {
            System.out.println("LOG:Called log in");
            try{
                return registerService.loginUser(request.params(":login"), request.params(":password"));
            }
            catch (UserNotFoundException ex){
                System.out.println("LOG ERROR: ERROR");
                response.status(404);
                return ex.getMessage();
            }
        }));

        //http://localhost:8080/register/oleksandr
        post("/register/:login", ((request, response) -> {
            System.out.println("LOG: Called register");
            try{
                return registerService.registerUser(request.params(":login"));
            }
            catch (IllegalArgumentException ex){
                System.out.println("LOG ERROR: ERROR");
                response.status(400);
                return ex.getMessage();
            }
        }));

        //http://localhost:8080/update/oleksandr/password/oleksandr2.0/12345
        put("/update/:login/:password/:newLogin/:newPassword", (((request, response) -> {
            System.out.println("LOG: Called update");
            try{
                return registerService.updateUser(
                        request.params(":login"),
                        request.params(":password"),
                        request.params(":newLogin"),
                        request.params(":newPassword")
                );
            } catch (UserNotFoundException ex){
                System.out.println("LOG ERROR: ERROR");
                response.status(404);
                return ex.getMessage();
            }
        })));

        //http://localhost:8080/delete/oleksandr/password
        delete("/delete/:login/:password", (((request, response) -> {
            System.out.println("LOG: Called update");
            try{
                registerService.deleteUser(
                        request.params(":login"),
                        request.params(":password")
                );
                response.status(200);
                return "User was deleted";
            } catch (UserNotFoundException ex){
                System.out.println("LOG ERROR: ERROR");
                response.status(404);
                return ex.getMessage();
            }
        })));
    }
}