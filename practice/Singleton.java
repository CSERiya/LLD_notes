package practice;

class demo {
    public static demo instance = null;

    private demo() {
    };

    public static demo getInstance() {
        if (instance == null) {
            synchronized (demo.class) {
                if (instance == null) {
                    instance = new demo();
                }
            }
        }
        return instance;
    }
}

public class Singleton {
    public static void main(String[] args) {
        // demo d1 = new demo();
        demo d1 = demo.getInstance();
        demo d2 = demo.getInstance();

        System.out.println(d1 == d2);
    }
}
