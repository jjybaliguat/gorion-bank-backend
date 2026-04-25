package com.justinejeraldbaliguat.bankingsystemproject.model;

public interface IUserAuth {
    public String authenticate(String username, String password);
    public void changePin(String oldPin, String newPin);
    public void logout();
}
