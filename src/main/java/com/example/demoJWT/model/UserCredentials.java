package com.example.demoJWT.model;

public class UserCredentials {

    private String username; // Nombre de usuario
    private String password; // Contraseña

public UserCredentials(String username, String password) {
        this.username = username;
        this.password = password;
    }
public String getUsername () {
    return username;
}
public void setUsername (String username) {
    this.username = username;
}
public String getPassword () {
    return password;
}
public void setPassword (String password) {
    this.password = password;
}


}
