package Application.models;

public class MenuItem {
    private String code;
    private String name;
    private double price;

    public MenuItem(String code, String name, double price) {
        this.code = code;
        this.name = name;
        this.price = price;
    }

<<<<<<< HEAD
    public void setCode(String c) {
        code = c;
    }

    public String getCode() {
        return code;
    }

    public void setName(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }

    public void setPrice(double p) {
=======
    public void setCode(String c){    
        code = c;
    }
    
    public String getCode(){
        return code;
    }

    public void setName(String n){   
        name = n;
    }
    
    public String getName(){
        return name;
    }

    public void setPrice(double p){
>>>>>>> 15c50cb0c5a7a6d4e880f76bcbcf36f45eb61951
        price = p;
    }

    public double getPrice() {
        return price;
    }
}
