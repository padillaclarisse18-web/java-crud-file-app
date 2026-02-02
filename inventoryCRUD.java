import java.io.*;
import java.util.*;

class Item implements Serializable {
    int id;
    String name;
    int quantity;
    double price;

    Item(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
}

public class InventoryCRUD {

    static Scanner scanner = new Scanner(System.in);
    static String FILE_NAME = "inventory.dat";

    public static void main(String[] args) {

        int choice = 0;

        while (choice != 5) {
            System.out.println("\n--- INVENTORY MENU ---");
            System.out.println("1. Add Item");
            System.out.println("2. View Items");
            System.out.println("3. Update Item");
            System.out.println("4. Delete Item");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            choice = readInt();

            if (choice == 1) {
                addItem();
            } else if (choice == 2) {
                viewItems();
            } else if (choice == 3) {
                updateItem();
            } else if (choice == 4) {
                deleteItem();
            } else if (choice == 5) {
                System.out.println("Program closed");
            } else {
                System.out.println("Invalid choice");
            }
        }
    }

    static ArrayList loadData() {
        ArrayList list = new ArrayList();

        try {
            FileInputStream fis = new FileInputStream(FILE_NAME);
            ObjectInputStream ois = new ObjectInputStream(fis);
            list = (ArrayList) ois.readObject();
            ois.close();
        } catch (Exception e) {
        }

        return list;
    }

    static void saveData(ArrayList list) {
        try {
            FileOutputStream fos = new FileOutputStream(FILE_NAME);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(list);
            oos.close();
        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    static void addItem() {
        ArrayList list = loadData();

        System.out.print("Enter Item ID: ");
        int id = readInt();

        for (int i = 0; i < list.size(); i++) {
            Item item = (Item) list.get(i);
            if (item.id == id) {
                System.out.println("Item ID already exists");
                return;
            }
        }

        System.out.print("Enter Item Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = readInt();

        System.out.print("Enter Price: ");
        double price = readDouble();

        if (name.equals("") || quantity < 0 || price < 0) {
            System.out.println("Invalid input");
            return;
        }

        list.add(new Item(id, name, quantity, price));
        saveData(list);
        System.out.println("Item added");
    }

    static void viewItems() {
        ArrayList list = loadData();

        if (list.size() == 0) {
            System.out.println("Inventory is empty");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            Item item = (Item) list.get(i);
            System.out.println(
                item.id + " | " + item.name +
                " | Qty: " + item.quantity +
                " | Price: " + item.price
            );
        }
    }

    static void updateItem() {
        ArrayList list = loadData();

        System.out.print("Enter Item ID to update: ");
        int id = readInt();

        for (int i = 0; i < list.size(); i++) {
            Item item = (Item) list.get(i);
            if (item.id == id) {
                System.out.print("New Name: ");
                String name = scanner.nextLine();

                System.out.print("New Quantity: ");
                int quantity = readInt();

                System.out.print("New Price: ");
                double price = readDouble();

                if (name.equals("") || quantity < 0 || price < 0) {
                    System.out.println("Invalid input");
                    return;
                }

                item.name = name;
                item.quantity = quantity;
                item.price = price;
                saveData(list);
                System.out.println("Item updated");
                return;
            }
        }

        System.out.println("Item not found");
    }

    static void deleteItem() {
        ArrayList list = loadData();

        System.out.print("Enter Item ID to delete: ");
        int id = readInt();

        for (int i = 0; i < list.size(); i++) {
            Item item = (Item) list.get(i);
            if (item.id == id) {
                list.remove(i);
                saveData(list);
                System.out.println("Item deleted");
                return;
            }
        }

        System.out.println("Item not found");
    }

    static int readInt() {
        int num = 0;
        boolean valid = false;

        while (!valid) {
            try {
                num = Integer.parseInt(scanner.nextLine());
                valid = true;
            } catch (Exception e) {
                System.out.print("Enter a valid number: ");
            }
        }

        return num;
    }

    static double readDouble() {
        double num = 0;
        boolean valid = false;

        while (!valid) {
            try {
                num = Double.parseDouble(scanner.nextLine());
                valid = true;
            } catch (Exception e) {
                System.out.print("Enter a valid decimal number: ");
            }
        }

        return num;
    }
}
