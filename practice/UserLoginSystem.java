package practice;

import java.util.*;

class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUserName() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }
}

class AuthService {
    private Database database;

    public AuthService(Database db) {
        this.database = db;
    }

    public boolean login(String username, String password) {
        if (username == null || password == null)
            return false;

        return database.validateUser(username, password);
    }
}

class Database {

    private Map<String, String> users;

    public Database() {
        users = new HashMap<>();
        users.put("admin", "1234");
    }

    public boolean validateUser(String username, String password) {
        if (username == null || password == null)
            return false;

        return users.containsKey(username) && users.get(username).equals(password);
    }
}

public class UserLoginSystem {
    public static void main(String[] args) {

        Database db = new Database();
        AuthService auth = new AuthService(db);

        User u1 = new User("admin", "1234");
        User u2 = new User("Riya", "3043");

        System.out.println(auth.login(u1.getUserName(), u1.getPassword()) ? "Login Successful" : "Login Failed!");
        System.out.println(auth.login(u2.getUserName(), u2.getPassword()) ? "Login Successful" : "Login Failed");

    }
}
