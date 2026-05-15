package service;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Order;
import model.OrderLine;
import model.Product;

public class OrderService {
    private List<Order> orders = new ArrayList<>();
    private ProductService productService;
    private Scanner sc = new Scanner(System.in);

    public OrderService(ProductService productService) {
        this.productService = productService;
    }

    public void createOrderInteractive() {
        System.out.println("--- Crear Pedido ---");
        Order order = new Order();
        List<Product> products = productService.getProducts();

        if (products.isEmpty()) {
            System.out.println("[!] No hay productos disponibles.");
            return;
        }

        while (true) {
            productService.list();
            System.out.print("ID del producto a añadir (0 para finalizar): ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("[!] Debe ingresar un ID.");
                continue;
            }

            int id;
            try {
                id = Integer.parseInt(input);
                if (id < 0) {
                    System.out.println("[!] ID inválido.");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("[!] ID inválido.");
                continue;
            }

            if (id == 0) break;

            Product p = productService.findById(id);
            if (p == null) {
                System.out.println("[!] Producto no encontrado.");
                continue;
            }

            int quantity;
            while (true) {
                System.out.print("Cantidad: ");
                String qtyInput = sc.nextLine().trim();
                try {
                    quantity = Integer.parseInt(qtyInput);
                    if (quantity <= 0) {
                        System.out.println("[!] La cantidad debe ser mayor que 0.");
                        continue;
                    }
                    if (quantity > p.getStock()) {
                        System.out.println("[!] Stock insuficiente. Disponible: " + p.getStock());
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("[!] Cantidad inválida.");
                }
            }

            order.addLine(new OrderLine(p, quantity));
            p.setStock(p.getStock() - quantity);
            System.out.println("*Producto añadido. Stock restante: " + p.getStock());
        }

        if (order.getLines().isEmpty()) {
            System.out.println("[!] No se añadieron productos al pedido. Pedido cancelado.");
            return;
        }

        orders.add(order);
        System.out.println("* Pedido creado exitosamente!");
        System.out.println(order);
    }

    public void listOrders() {
        if (orders.isEmpty()) {
            System.out.println("[!] No hay pedidos.");
            return;
        }

        System.out.println("--- Lista de pedidos ---");
        for (Order order : orders) {
            System.out.println(order);
            System.out.println("-----------------------");
        }
    }
}