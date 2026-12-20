package pl.aleksandrow.migawka.dto;

import pl.aleksandrow.migawka.model.Role;

public class AppUserResponse {
    private Integer appUserId;
    private String firstName;
    private String lastName;
    private String username;
    private Role role;
    private boolean archived;


    public AppUserResponse() {
    }

    public AppUserResponse(Integer appUserId, String firstName, String lastName, String username, Role role, boolean archived) {
        this.appUserId = appUserId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.role = role;
        this.archived = archived;
    }

    public Integer getAppUserId() {
        return appUserId;
    }

    public void setAppUserId(Integer appUserId) {
        this.appUserId = appUserId;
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isArchived() {
        return archived;
    }

    public void setArchived(boolean archived) {
        this.archived = archived;
    }
}
