package service;
import java.util.List;
import java.util.Scanner;

import model.Product;

public class ProductService {
    private List<Product> products = new java.util.ArrayList<>();

    public void add(String name, double price, int stock) {
        Product newProduct = new Product(name, price, stock);
        products.add(newProduct);
        System.out.println("* Producto añadido: " + newProduct);
    }

    public void list() {
        if (products.isEmpty()) {
            System.out.println("[!] No hay productos cargados.");
            return;
        }
        System.out.println("\n--- Lista de productos ---");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public Product findById(int id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void update(int id, double newPrice, int newStock) {
        Product p = findById(id);
        if (p != null) {
            p.setPrice(newPrice);
            p.setStock(newStock);
            System.out.println("* Producto actualizado: " + p);
        }
    }

    public void remove(int id) {
        Product p = findById(id);
        if (p != null) {
            products.remove(p);
            System.out.println("+ Producto removido: " + p.getName());
        }
    }

    public List<Product> getProducts() {
        return products;
    }

    // ===== Métodos interactivos =====
    public void addProductInteractive(Scanner sc) {
        System.out.println("--- Añadir Producto ---");

        String name;
        while (true) {
            System.out.print("Nombre: ");
            name = sc.nextLine().trim();
            if (!name.isEmpty()) break;
            System.out.println("[!] Nombre inválido.");
        }

        double price;
        while (true) {
            System.out.print("Precio: ");
            try {
                price = Double.parseDouble(sc.nextLine().trim());
                if (price > 0) break;
            } catch (NumberFormatException ignored) {}
            System.out.println("[!] Precio inválido.");
        }

        int stock;
        while (true) {
            System.out.print("Stock: ");
            try {
                stock = Integer.parseInt(sc.nextLine().trim());
                if (stock >= 0) break;
            } catch (NumberFormatException ignored) {}
            System.out.println("[!] Stock inválido.");
        }

        add(name, price, stock);
    }

    public void updateProductInteractive(Scanner sc) {
        System.out.println("--- Actualizar Producto ---");
        Product p = null;
        int id;
        while (true) {
            System.out.print("ID del producto: ");
            try {
                id = Integer.parseInt(sc.nextLine().trim());
                if (id > 0) {
                    p = findById(id);
                    if (p != null) break;
                    System.out.println("[!] No existe un producto con ese ID.");
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("[!] ID inválido. Intente nuevamente.");
        }

        System.out.println("Producto encontrado: " + p);

        double price;
        while (true) {
            System.out.print("Nuevo precio: ");
            try {
                price = Double.parseDouble(sc.nextLine().trim());
                if (price > 0) break;
            } catch (NumberFormatException ignored) {}
            System.out.println("[!] Precio inválido.");
        }

        int stock;
        while (true) {
            System.out.print("Nuevo stock: ");
            try {
                stock = Integer.parseInt(sc.nextLine().trim());
                if (stock >= 0) break;
            } catch (NumberFormatException ignored) {}
            System.out.println("[!] Stock inválido.");
        }

        update(id, price, stock);
    }

    public void removeProductInteractive(Scanner sc) {
        System.out.println("--- Eliminar Producto ---");
        Product p = null;
        int id;
        while (true) {
            System.out.print("ID del producto: ");
            try {
                id = Integer.parseInt(sc.nextLine().trim());
                if (id > 0) {
                    p = findById(id);
                    if (p != null) break;
                    System.out.println("[!] No existe un producto con ese ID.");
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("[!] ID inválido. Intente nuevamente.");
        }

        remove(id);
    }
}