package patterns.Singletondesign;

public class ThreadSafeSingleton {
    private static ThreadSafeSingleton instance = new ThreadSafeSingleton();

    private ThreadSafeSingleton() {
        System.out.println("Singleton Constructor Called!");
    }

    public static ThreadSafeSingleton getInstance() {
        return instance;
    }

    public static void main(String[] args) {
        ThreadSafeSingleton s1 = ThreadSafeSingleton.getInstance();
        ThreadSafeSingleton s2 = ThreadSafeSingleton.getInstance();

        System.out.println(s1 == s2);
    }
}