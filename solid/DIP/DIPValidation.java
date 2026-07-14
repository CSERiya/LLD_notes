// Abstraction (Interface)
interface Database {
    void save(String data);
}

// low-level module
class saveToMySQLdb implements Database {

    @Override
    public void save(String data) {
        System.out.println("Executing SQL Query: INSERT INTO users VALUES('" + data + "');");
    }
}

class saveToMongodb implements Database {

    @Override
    public void save(String data) {
        System.out.println("Executing MongoDb function: db.users.insert({name: '" + data + "');");
    }
}

// High-level module (Now loosely coupled via Dependency Injection)
class UserService {
    private final Database db;

    public UserService(Database db) {
        this.db = db;
    }

    public void storeUser(String user) {
        db.save(user);
    }
}

public class DIPValidation {
    public static void main(String[] args) {
        saveToMySQLdb SQLdb = new saveToMySQLdb();
        saveToMongodb mongodb = new saveToMongodb();

        UserService service1 = new UserService(SQLdb);
        service1.storeUser("Rohit");

        UserService service2 = new UserService(mongodb);
        service2.storeUser("Riya");
    }

}
