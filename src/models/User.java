package models;

public class User {
    private String userId;
    private String userName;
    private String userUsername;
    private String userPassword;
    private String role;

    public User(String userId, String userName, String userUsername, String userPassword, String role) {
        this.userId = userId;
        this.userName = userName;
        this.userUsername = userUsername;
        this.userPassword = userPassword;
        this.role = role;
    }

    public String getUserId() { return userId; }
    public String getUserName() { return userName; }
    public String getUserUsername() { return userUsername; }
    public String getUserPassword() { return userPassword; }
    public String getUserRole() { return role; }

    public void setUserName(String name) { this.userName = name; }
    public void setUserUsername(String username) { this.userUsername = username; }
    public void setUserPassword(String password) { this.userPassword = password; }

    public String toFileString() {
        return userId + "|" + userName + "|" + userUsername + "|" + userPassword + "|" + role;
    }
}
