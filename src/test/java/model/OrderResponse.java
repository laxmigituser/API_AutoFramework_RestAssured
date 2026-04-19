package model;

import lombok.Data;

import java.util.List;

@Data
public class OrderResponse {
    private String orderId;
    private String status;
    private Customer customer;
    private List<Item> items;

    @Data
    public static class Customer {
        private String name;
        private String email;
    }

    @Data
    public static class Item {
        private String name;
        private int quantity;
        private double price;
    }
}

