package com.ai.Resume.analyser.model;
import jakarta.validation.constraints.Pattern;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class userRegister {

    @NotBlank(message = "username must not be empty")
    private String username;

    @Id
    @Email(message = "enter a valid email")
    @NotBlank(message = "email must not be empty")
    private String email;

    @Pattern(
    	    regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,16}$",
    	    message = "Password must contain 8-16 characters, one uppercase letter, one lowercase letter, one number and one special character"
    	)
    	private String password;
    @Size(min = 6, max = 6, message = "OTP must be 6 characters")
    @NotBlank(message = "OTP must not be empty")
    private String verifyotp;

}
