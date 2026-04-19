package model;

import lombok.Data;

import java.util.List;
@Data
public class CreateOrderRequest {
    private String customerName;
    private List<Item> items;
    private Payment payment;
    @Data
    public static class Item {
        private String name;
        private int quantity;
        private double price;
    }
    @Data
    public static class Payment {
        private String method;
        private boolean paid;
    }
}
