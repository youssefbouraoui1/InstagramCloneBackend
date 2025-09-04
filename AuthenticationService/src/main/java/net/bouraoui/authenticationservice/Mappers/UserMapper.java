package net.bouraoui.authenticationservice.Mappers;


import net.bouraoui.authenticationservice.DTO.UserDTO;
import net.bouraoui.authenticationservice.Entities.User;

public class UserMapper {

    public static User MapToUser(UserDTO dto){
        User user = User.builder()
                .complete_name(dto.getComplete_name())
                .username(dto.getUsername())
                .password(dto.getPassword())
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .build();

        return user;
    }

    public static UserDTO MapToUserDTO(User ent){
        UserDTO dto = UserDTO.builder()
                .complete_name(ent.getComplete_name())
                .username(ent.getUsername())
                .password(ent.getPassword())
                .email(ent.getEmail())
                .phoneNumber(ent.getPhoneNumber())
                .build();

        return dto;
    }
}
