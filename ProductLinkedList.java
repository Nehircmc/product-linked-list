package linklist;

import java.util.Scanner;

public class ProductLinkedList {

    Node head; // head of list

    // Product class to store product information
    static class Product {
        String productName;
        String productCategory;
        double productPrice;
        int quantity;

        // Constructor for the Product class
        public Product(String productName, String productCategory, double productPrice, int quantity) {
            this.productName = productName;
            this.productCategory = productCategory;
            this.productPrice = productPrice;
            this.quantity = quantity;
        }
    }

    // Linked list Node
    static class Node {
        Product product;  // Store product information
        Node next;  // Next node in the list

        // Constructor for the Node class
        Node(Product product) {
            this.product = product;
            this.next = null;
        }
    }

    // Method to insert a new product node in numerical order based on quantity
    public static sooru1 insert(sooru1 list, Product product) {
        Node newNode = new Node(product);

        // If the list is empty or the new product has less quantity than the head product
        if (list.head == null || list.head.product.quantity > product.quantity) {
            newNode.next = list.head;
            list.head = newNode;
        } else {
            // Traverse the list to find the correct insertion point
            Node current = list.head;
            while (current.next != null && current.next.product.quantity <= product.quantity) {
                current = current.next;
            }
            // Insert the new node after the found position
            newNode.next = current.next;
            current.next = newNode;
        }

        return list;
    }

    // Method to remove a product by its name
    public static sooru1 remove(sooru1 list, String productName) {
        if (list.head == null) {
            System.out.println("The list is empty.");
            return list;
        }

        // If the product to be removed is the head
        if (list.head.product.productName.equals(productName)) {
            list.head = list.head.next; // Move head to the next node
            System.out.println("Product '" + productName + "' removed from the list.");
            return list;
        }

        // Traverse the list to find the product by name
        Node current = list.head;
        while (current.next != null && !current.next.product.productName.equals(productName)) {
            current = current.next;
        }

        // If product is found, remove it
        if (current.next != null) {
            current.next = current.next.next; // Bypass the node to remove it
            System.out.println("Product '" + productName + "' removed from the list.");
        } else {
            System.out.println("Product with name '" + productName + "' not found.");
        }

        return list;
    }

    // Method to print the linked list
    public static void printList(sooru1 list) {
        Node currNode = list.head;

        if (currNode == null) {
            System.out.println("The list is empty.");
            return;
        }

        System.out.println("Product List:");

        // Traverse through the LinkedList
        while (currNode != null) {
            // Print the product information at the current node
            Product p = currNode.product;
            System.out.println("Product Name: " + p.productName);
            System.out.println("Category: " + p.productCategory);
            System.out.println("Price: " + p.productPrice);
            System.out.println("Quantity: " + p.quantity);
            System.out.println("-------------------------");

            // Move to next node
            currNode = currNode.next;
        }
    }

    // Method to prompt user for product details and insert a new product
    public static sooru1 addNewProduct(sooru1 list) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for product details
        System.out.println("Enter the product name:");
        String name = scanner.nextLine();

        System.out.println("Enter the product category:");
        String category = scanner.nextLine();

        System.out.println("Enter the product price:");
        double price = scanner.nextDouble();

        System.out.println("Enter the product quantity:");
        int quantity = scanner.nextInt();

        // Create a new Product object with the input data
        Product newProduct = new Product(name, category, price, quantity);

        // Insert the product into the list, maintaining sorted order by quantity
        list = insert(list, newProduct);

        return list;
    }

    // Main menu and user input handling
    public static void main(String[] args) {
        sooru1 list = new sooru1();
        Scanner scanner = new Scanner(System.in);
        int choice;

        // Add some initial products to the list (for testing)
        list = insert(list, new Product("Armchair", "Furniture", 3000.0, 10));
        list = insert(list, new Product("Socks", "Clothing", 80.0, 25));
        list = insert(list, new Product("Carrot", "Vegetables", 5.0, 32));
        list = insert(list, new Product("Earphones", "Electronics", 2500.0, 20));

        do {
            // Display the menu
            System.out.println("\n=== Product Management Menu ===");
            System.out.println("1. Add a new product");
            System.out.println("2. Remove a product");
            System.out.println("3. Print all products");
            System.out.println("4. Exit");
            System.out.print("Please enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    // Add a new product
                    list = addNewProduct(list);
                    break;
                case 2:
                    // Remove a product
                    System.out.print("Enter the product name to remove: ");
                    String productNameToRemove = scanner.nextLine();
                    list = remove(list, productNameToRemove);
                    break;
                case 3:
                    // Print all products
                    printList(list);
                    break;
                case 4:
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 4);

        scanner.close();
    }
}