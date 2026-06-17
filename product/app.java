package product;
   import java.util.HashMap;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Name: " + name + ", Price: " + price);
    }
}

public class app {
    public static void main(String[] args) {

        HashMap<Integer, Product> map = new HashMap<>();

        map.put(101, new Product("Laptop", 50000));
        map.put(102, new Product("Mobile", 25000));
        map.put(103, new Product("Headphones", 2000));

        for (Integer id : map.keySet()) {
            System.out.print("ID: " + id + " ");
            map.get(id).display();
        }
    }
}   
