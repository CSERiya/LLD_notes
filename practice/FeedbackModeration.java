package practice;

class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}

class Feedback {
    private String message;
    private int rating;
    private User users;

    public Feedback(String message, int rating, User user) {
        this.message = message;
        this.rating = rating;
        this.users = user;
    }

    public String getMessage() {
        return message;
    }

    public int getRating() {
        return rating;
    }

    public User getUser() {
        return users;
    }
}

class FeedbackValidator {

    public boolean validateName(User user) {
        return user != null &&
                user.getName() != null &&
                !user.getName().isEmpty();
    }

    public boolean validateMessage(String message) {
        if (message == null || message.length() < 10)
            return false;

        String lower = message.toLowerCase();
        return !(lower.contains("spam") || lower.contains("fake") || lower.contains("scam"));
    }

    public boolean validateRating(int rating) {
        return rating > 0;
    }

    public boolean isValid(Feedback feedback) {
        if (feedback == null)
            return false;
        return validateName(feedback.getUser()) && validateMessage(feedback.getMessage())
                && validateRating(feedback.getRating());
    }
}

class FeedbackService {
    private FeedbackValidator validator;

    public FeedbackService(FeedbackValidator validator) {
        this.validator = validator;
    }

    public String submitFeedback(Feedback feedback) {
        if (!validator.isValid(feedback)) {
            return "Rejected";
        }

        if (feedback.getRating() < 3) {
            return "Flagged";
        }
        return "Approved";
    }
}

public class FeedbackModeration {
    public static void main(String[] args) {
        FeedbackValidator validator = new FeedbackValidator();
        FeedbackService service = new FeedbackService(validator);

        User u1 = new User("Riya Kumari");
        Feedback f1 = new Feedback("This course is a saviour.", 4, u1);

        User u2 = new User("Rishabh");
        Feedback f2 = new Feedback("Very bad experience.", 1, u2);

        User u3 = new User("Priya");
        Feedback f3 = new Feedback("apam content.", 0, u3);

        System.out.println(service.submitFeedback(f1));
        System.out.println(service.submitFeedback(f2));
        System.out.println(service.submitFeedback(f3));
    }
}
