package net.bouraoui.authenticationservice.Services;


import net.bouraoui.authenticationservice.DTO.UserDTO;
import org.springframework.mail.SimpleMailMessage;
import net.bouraoui.authenticationservice.Requests.SignUpWithEmail;
import org.springframework.mail.javamail.JavaMailSender;

import java.util.Random;


public interface UserService  {

    UserDTO createUser(SignUpWithEmail req);

    public String GenergenerateAndSendCode(String email);

    public boolean validateCode(String email, String code);

}
