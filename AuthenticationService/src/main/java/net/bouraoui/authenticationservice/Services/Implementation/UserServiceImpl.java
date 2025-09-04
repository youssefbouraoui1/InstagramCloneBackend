package net.bouraoui.authenticationservice.Services.Implementation;


import net.bouraoui.authenticationservice.DTO.UserDTO;
import net.bouraoui.authenticationservice.Entities.User;
import net.bouraoui.authenticationservice.Entities.VerificationCode;
import net.bouraoui.authenticationservice.Mappers.UserMapper;
import net.bouraoui.authenticationservice.Repository.UserRepo;
import net.bouraoui.authenticationservice.Repository.VerificationCodeRepo;
import net.bouraoui.authenticationservice.Requests.SignUpWithEmail;
import net.bouraoui.authenticationservice.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    UserRepo userRepo;

    VerificationCodeRepo verificationCodeRepo;

    JavaMailSender mailSender;


    public UserDTO createUser(SignUpWithEmail req) {
        User user = User.builder()
                .complete_name("default")
                .username("default")
                .email(req.getEmail())
                .build();
        userRepo.save(user);
        return UserMapper.MapToUserDTO(user);
    }

    public String GenergenerateAndSendCode(String email){
        String code = generateUniqueCode();
        VerificationCode verificationCode = new VerificationCode();
        verificationCode.setEmail(email);
        verificationCode.setCode(code);
        verificationCode.setCreatedAt(LocalDateTime.now());
        verificationCode.setEndDate(LocalDateTime.now().plusMinutes(1));

        verificationCodeRepo.save(verificationCode);

        boolean emailSent = sendEmail(email, code);
        if (!emailSent) {
            throw new RuntimeException("Failed to send verification email.");
        }
        return "the code has been sent successfuly to"+email;
    };

    private String generateUniqueCode(){
        return String.format("%06d", new Random().nextInt(1000000));
    };

    private boolean sendEmail(String to, String code){
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("Your Verification Code");
            message.setText("Your verification code is: " + code);
            mailSender.send(message);
            return true;
        } catch (Exception e) {
            System.err.println("Error sending email: " + e.getMessage());
            return false;
        }

    };
    public boolean validateCode(String email, String code){
        VerificationCode verificationCode = verificationCodeRepo.findByEmail(email);
        if (verificationCode != null) {

            return verificationCode.getCode().equals(code) &&
                    LocalDateTime.now().isBefore(verificationCode.getEndDate());
        }
        return false;
    };


}
