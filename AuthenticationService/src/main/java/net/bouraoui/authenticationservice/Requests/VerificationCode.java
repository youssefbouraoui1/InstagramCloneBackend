package net.bouraoui.authenticationservice.Requests;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter@Setter@AllArgsConstructor@NoArgsConstructor
public class VerificationCode {

    private String email;

    private String verificationCode;
}
