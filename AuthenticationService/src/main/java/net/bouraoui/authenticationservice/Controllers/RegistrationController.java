package net.bouraoui.authenticationservice.Controllers;


import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import net.bouraoui.authenticationservice.Entities.User;
import net.bouraoui.authenticationservice.Repository.UserRepo;
import net.bouraoui.authenticationservice.Requests.CompleteName;
import net.bouraoui.authenticationservice.Requests.SignUpWithEmail;
import net.bouraoui.authenticationservice.Requests.VerificationCode;
import net.bouraoui.authenticationservice.Services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@AllArgsConstructor
public class RegistrationController {


    private UserService userService;

    private UserRepo userRepo;

    @PostMapping("/RgistrationEmail")
    public ResponseEntity<?> getEmail(@Valid @RequestBody SignUpWithEmail signUpWithEmail) {
        try {
            if(userRepo.findByEmail(signUpWithEmail.getEmail()).isPresent()) {
                throw new RuntimeException("There is already an account with this email"+signUpWithEmail.getEmail());
            }
            userService.createUser(signUpWithEmail);
            String response = userService.GenergenerateAndSendCode(signUpWithEmail.getEmail());
            return ResponseEntity.ok(response);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/validateCode")
    public ResponseEntity<?> validateCode(@RequestBody VerificationCode verificationCode) {
        Boolean response = userService.validateCode(verificationCode.getEmail(), verificationCode.getVerificationCode());
        if(response){
            return ResponseEntity.status(HttpStatus.OK).body("The code is correct");
        }
        else{
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("The code is incorrect");
        }
    }

    @PostMapping("/completeRegistration")
    public ResponseEntity<?> completeRegistration(@RequestBody CompleteName completeName) {
        try {
        User user = userRepo.findByEmail(completeName.getEmail()).get();
        user.setComplete_name(completeName.getComplete_name());
        userRepo.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("User has been registered successfully");}
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
}