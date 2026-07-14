// Same argument type or broader (like Object for String) should be used by the child class.

class Parent {
    public void print(String msg) {
        System.out.println("Parent msg: " + msg);
    }
}

class Child extends Parent {
    @Override
    public void print(String msg) {
        System.out.println("Child msg: " + msg);
    }
}

class Client {
    private Parent p;

    public Client(Parent p) {
        this.p = p;
    }

    public void printMsg() {
        p.print("Hello");
    }
}

class MethodArgumentRule {
    public static void main(String[] args) {
        Parent p = new Parent();
        Parent c = new Child();

        // Client client = new Client(p);
        Client client = new Client(c);
        client.printMsg();
    }
}