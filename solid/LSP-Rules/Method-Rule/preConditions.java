// A Precondition must be statisfied before a method can be executed.
// Sub classes can weaken the precondition but cannot strengthen it.

class User {
    // PreCondition: Password must be at least 8 characters long
    public void setPassword(String password) {
        if (password.length() < 8)
            throw new IllegalArgumentException("Password must be at least 8 characters long!");

        System.out.println("Password saved successfully!");
    }
}

class AdminUser extends User {
    // Precondition: Password must be at least 6 characters
    @Override
    public void setPassword(String password) {
        if (password.length() < 6)
            throw new IllegalArgumentException("Password must be at least 6 characters long!");
        System.out.println("Password saved successfully!");
    }
}

public class preConditions {
    public static void main(String[] args) {
        User u = new User();
        User Admin = new AdminUser();

        // u.setPassword("riya");
        // u.setPassword("riyakumari");
        Admin.setPassword("priyakumari");
    }

}