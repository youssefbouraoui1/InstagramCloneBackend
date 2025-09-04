package net.bouraoui.authenticationservice.Requests;


import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class CompleteName {

    private String email;

    private String complete_name;
}
