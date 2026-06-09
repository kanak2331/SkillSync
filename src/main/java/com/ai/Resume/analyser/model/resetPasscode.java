package com.ai.Resume.analyser.model;
import jakarta.validation.constraints.Pattern;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class resetPasscode {
    @Email
    @NotBlank
    private String email;

    @NotBlank
    @Size(min=6 ,max=6)
    private String otp;

    @Pattern(
    	    regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,16}$",
    	    message = "Password must contain 8-16 characters, one uppercase letter, one lowercase letter, one number and one special character"
    	)
    	private String password;
}
