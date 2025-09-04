package net.bouraoui.authenticationservice.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.util.UUID;

@Builder@Data@AllArgsConstructor@NoArgsConstructor
@Getter@Setter
public class UserDTO {

    private UUID id;

    private String complete_name;

    public String username;

    private String password;

    @Email
    private String email;

    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$")
    private String phoneNumber;
}
