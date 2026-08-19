package org.example.model;

import lombok.Data;

@Data
public class OrderEvent {

    private Long orderId;
    private String status;

    public OrderEvent() {
    }

    public OrderEvent(Long orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }

    // getters and setters
}