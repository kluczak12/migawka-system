package pl.aleksandrow.migawka.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import pl.aleksandrow.migawka.model.Role;

public class AppUserRequest {
    @NotBlank(message = "Imię jest wymagane")
    @Size(max = 70, message = "Imię może mieć maksymalnie 70 znaków")
    private String firstName;

    @NotBlank(message = "Nazwisko jest wymagane")
    @Size(max = 70, message = "Nazwisko może mieć maksymalnie 70 znaków")
    private String lastName;

    @NotBlank(message = "Login jest wymagany")
    @Size(max = 70, message = "Login może mieć maksymalnie 70 znaków")
    private String username;

    @Size(min = 8, max = 100, message = "Hasło musi mieć od 8 do 100 znaków")
    private String password;

    @NotNull(message = "Rola użytkownika jest wymagana")
    private Role role;


    public AppUserRequest() {
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
