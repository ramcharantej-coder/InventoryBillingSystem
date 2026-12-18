
package com.inventory;

import java.util.ArrayList;
import java.util.Scanner;

class Product {

    int productId;
    String productName;
    double price;
    int quantity;

    Product(int productId, String productName,
            double price, int quantity) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    void displayProduct() {

        System.out.println(
            productId + "\t" +
            productName + "\t" +
            price + "\t" +
            quantity
        );
    }
}

public class InventoryBillingSystem {

    static ArrayList<Product> products =
            new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Stock");
            System.out.println("5. Sell Product");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewProducts();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    updateStock();
                    break;

                case 5:
                    sellProduct();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    static void addProduct() {

        System.out.print("Enter Product ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (findProduct(id) != null) {
            System.out.println("Product ID already exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Product Price: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Product Quantity: ");
        int quantity = Integer.parseInt(sc.nextLine());

        if (price <= 0 || quantity < 0) {
            System.out.println("Invalid price or quantity!");
            return;
        }

        Product p = new Product(id, name, price, quantity);

        products.add(p);

        System.out.println("Product added successfully!");
    }

    static void viewProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        System.out.println("\nID\tName\tPrice\tQuantity");

        for (Product p : products) {
            p.displayProduct();
        }
    }

    static void searchProduct() {

        System.out.print("Enter Product ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Product p = findProduct(id);

        if (p != null) {
            System.out.println("Product Found:");
            p.displayProduct();
        } else {
            System.out.println("Product not found!");
        }
    }

    static void updateStock() {

        System.out.print("Enter Product ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter additional quantity: ");
        int quantity = Integer.parseInt(sc.nextLine());

        if (quantity <= 0) {
            System.out.println("Enter a positive quantity!");
            return;
        }

        p.quantity += quantity;

        System.out.println("Stock updated successfully!");
    }

    static void sellProduct() {

        System.out.print("Enter Product ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter selling quantity: ");
        int quantity = Integer.parseInt(sc.nextLine());

        if (quantity <= 0 || quantity > p.quantity) {
            System.out.println("Invalid quantity or insufficient stock!");
            return;
        }

        double total = p.price * quantity;

        p.quantity -= quantity;

        System.out.println("\n========== CUSTOMER BILL ==========");
        System.out.println("Product Name: " + p.productName);
        System.out.println("Price: " + p.price);
        System.out.println("Quantity: " + quantity);
        System.out.println("-----------------------------------");
        System.out.println("Total Amount: Rs. " + total);
        System.out.println("===================================");

        System.out.println("Product sold successfully!");
    }

    static Product findProduct(int id) {

        for (Product p : products) {

            if (p.productId == id) {
                return p;
            }
        }

        return null;
    }
}
