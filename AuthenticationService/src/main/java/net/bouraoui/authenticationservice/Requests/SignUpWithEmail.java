package net.bouraoui.authenticationservice.Requests;

import jakarta.validation.constraints.Email;
import lombok.Getter;

@Getter
public class SignUpWithEmail {

    @Email
    private String email;
}
