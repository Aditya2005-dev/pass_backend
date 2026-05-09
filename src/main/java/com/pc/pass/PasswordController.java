package com.pc.pass;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class PasswordController {

    @PostMapping("/check")
    public String checkPassword(
            @RequestBody String password){

        boolean hasSymbol =
        password.matches(".*[!@#$%^&*()].*");

        if(password.length() < 5 && !hasSymbol){

            return "Weak Password";
        }

        else if(password.length() >= 5 && hasSymbol){

            return "Strong Password";
        }

        else{

            return "Medium Password";
        }
    }
}