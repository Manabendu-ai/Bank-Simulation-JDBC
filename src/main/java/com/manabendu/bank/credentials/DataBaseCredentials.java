package com.manabendu.bank.credentials;

public abstract class DataBaseCredentials {
    private final static String url = "jdbc:mysql://localhost:3306/Bank";
    private final static String admin = "manabendu";
    private final static String password = "Mk7riku@23";

    public static String getUrl() {
        return url;
    }

    public static String getAdmin() {
        return admin;
    }

    public static String getPassword() {
        return password;
    }
}
