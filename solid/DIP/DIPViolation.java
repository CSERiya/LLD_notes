// low-level module
class saveToMySQLdb {
    public void saveToSQL(String data) {
        System.out.println("Executing SQL Query: INSERT INTO users VALUES('" + data + "');");
    }
}

class saveToMongodb {
    public void saveToMongo(String data) {
        System.out.println("Executing MongoDb function: db.users.insert({name: '" + data + "');");
    }
}

// High-level module (Tightly coupled)
class UserService {
    private final saveToMySQLdb sqldb = new saveToMySQLdb();
    private final saveToMongodb mongo = new saveToMongodb();

    public void storeUserToSQL(String user) {
        sqldb.saveToSQL(user);
    }

    public void storeUserToMongo(String user) {
        mongo.saveToMongo(user);
    }
}

public class DIPViolation {
    public static void main(String[] args) {
        UserService service = new UserService();
        service.storeUserToSQL("Rohit");
        service.storeUserToMongo("Riya");
    }

}
