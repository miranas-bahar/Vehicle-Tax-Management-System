import java.util.*;

abstract class Vehicle { // Abstraction
    private String id;          // Encapsulation
    private String ownerName;
    private int engineCC;

    public Vehicle(String id, String ownerName, int engineCC) {
        this.id = id;
        this.ownerName = ownerName;
        this.engineCC = engineCC;
    }

    public String getId() { return id; }
    public String getOwnerName() { return ownerName; }
    public int getEngineCC() { return engineCC; }

    public abstract int calculateTax(); // Polymorphism target

    public void show() {
        System.out.println("ID: " + id + " | Owner: " + ownerName +
                " | CC: " + engineCC + " | Tax: " + calculateTax());
    }
}

class Car extends Vehicle { // Inheritance
    public Car(String id, String ownerName, int engineCC) {
        super(id, ownerName, engineCC);
    }

    @Override
    public int calculateTax() { // Polymorphism (override)
        int base = 2000;
        return base + (getEngineCC() * 2);
    }
}

public class VehicleTaxManagementSystem {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Vehicle> list = new ArrayList<>();

    static void addCar() {
        System.out.print("Car ID: ");
        String id = sc.nextLine().trim();
        System.out.print("Owner Name: ");
        String owner = sc.nextLine().trim();
        System.out.print("Engine CC: ");
        int cc = Integer.parseInt(sc.nextLine().trim());

        Vehicle v = new Car(id, owner, cc); // Polymorphism
        list.add(v);
        System.out.println("✅ Added:");
        v.show();
    }

    // Insertion Sort by calculated tax (ascending)
    static void sortByTax() {
        for (int i = 1; i < list.size(); i++) {
            Vehicle key = list.get(i);
            int keyTax = key.calculateTax();
            int j = i - 1;

            while (j >= 0 && list.get(j).calculateTax() > keyTax) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    static void showSorted() {
        if (list.isEmpty()) {
            System.out.println("No cars added yet.");
            return;
        }
        sortByTax();
        System.out.println("---- Sorted by Tax (Low -> High) ----");
        for (Vehicle v : list) v.show();
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1) Add Car");
            System.out.println("2) Show Sorted by Tax");
            System.out.println("3) Exit");
            System.out.print("Choose: ");
            String ch = sc.nextLine().trim();

            if (ch.equals("1")) addCar();
            else if (ch.equals("2")) showSorted();
            else if (ch.equals("3")) { System.out.println("Bye!"); break; }
            else System.out.println("Invalid.");
        }
    }
}