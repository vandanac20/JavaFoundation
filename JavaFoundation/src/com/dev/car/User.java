package com.dev.car;

public class User {
    private String name;
    private String email;
    private String password;
    
    private boolean isValidName(String name) {
        return name != null && name.trim().contains(" ");
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.endsWith(".com");
    }

    private boolean isValidPassword(String password) {
        return password != null &&
               password.length() >= 6 &&
               password.matches(".*[a-zA-Z].*") &&
               password.matches(".*\\d.*") &&
               password.matches(".*[^a-zA-Z\\d\\s].*");
    }

    public boolean isValidUser() {
        return isValidName(name) && isValidEmail(email) && isValidPassword(password);
    }

    public User(String name, String email, String password) {
        if (!isValidName(name)) {
            System.out.println("Invalid name format. Must include space between first and last name.");
        } else {
            this.name = name;
        }
 
        if (!isValidEmail(email)) {
            System.out.println("Invalid email format. Must contain '@' and end with '.com'.");
        } else {
            this.email = email;
        }

        if (!isValidPassword(password)) {
            System.out.println("Weak password. Must include letters, digits, and special characters.");
        } else {
            this.password = password;
        }
    }

    

    @Override
    public String toString() {
        return "name= " + name + ", email= " + email ;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        User other = (User) obj;
        return name.equals(other.name) &&
               email.equals(other.email) &&
               password.equals(other.password);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + email.hashCode() + password.hashCode();
    }
}
