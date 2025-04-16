package ch.supsi.web.cardgames.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class User {
    private String firstName;

    private String lastName;

    private String username;

    private String password;

    private String passwordConfirm;
}
