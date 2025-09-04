package net.bouraoui.authenticationservice.Requests;

import jakarta.validation.constraints.Pattern;

public class SignUpWithPhone {

    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$")
    private String phone;
}
