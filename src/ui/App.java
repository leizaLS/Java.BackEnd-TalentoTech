package ui;
import java.util.Scanner;

import service.OrderService;
import service.ProductService;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductService productService = new ProductService();
        OrderService orderService = new OrderService(productService);

        // Producto de prueba
        productService.add("productoPrueba", 99.00, 10);

        int option = -1;

        System.out.println("\n==================== SISTEMA DE GESTIÓN - TECHLAB ====================");
        System.out.println("1) Añadir producto");
        System.out.println("2) Listar productos");
        System.out.println("3) Actualizar producto");
        System.out.println("4) Eliminar producto");
        System.out.println("5) Crear un pedido");
        System.out.println("6) Listar pedidos");
        System.out.println("7) Salir");

        while (option != 7) {
            System.out.print("\n*Elija una opción del menú (1-7): ");
            String input = sc.nextLine().trim();

            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("[!] Opción inválida.");
                continue;
            }

            switch (option) {
                case 1 -> productService.addProductInteractive(sc);
                case 2 -> productService.list();
                case 3 -> productService.updateProductInteractive(sc);
                case 4 -> productService.removeProductInteractive(sc);
                case 5 -> orderService.createOrderInteractive();
                case 6 -> orderService.listOrders();
                case 7 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("[!] Opción inválida. Ingrese un número del 1 al 7.");
            }
        }

        sc.close();
    }
}