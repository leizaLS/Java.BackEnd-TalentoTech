package model;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int counterOrder = 1;

    private int id;
    private List<OrderLine> lines;

    public Order() {
        this.id = counterOrder++;
        this.lines = new ArrayList<>();
    }

    public void addLine(OrderLine line) {
        lines.add(line);
    }

    // 🔹 Agregado getter para acceder a las líneas del pedido
    public List<OrderLine> getLines() {
        return lines;
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderLine line : lines) {
            total += line.getSubtotal();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido ID: ").append(id).append("\n");
        for (OrderLine line : lines) {
            sb.append(" - ").append(line.getProduct().getName())
              .append(" x").append(line.getQuantity())
              .append(" = $").append(line.getSubtotal()).append("\n");
        }
        sb.append("Total: $").append(calculateTotal());
        return sb.toString();
    }
}