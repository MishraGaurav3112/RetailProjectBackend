package com.learning.Retailproject.io;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderedResponse {

    private String orderId;
    private String customerName;
    private String phoneNumber;
    private List<OrderedResponse.OrderedItemResponse> items;
    private Double subtotal;
    private Double tax;
    private Double grandTotal;
    private PaymentMethod paymentMethod;
    private LocalDateTime createdAt;
    private PaymentDetails paymentDetails;


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class OrderedItemResponse{
        private String itemId;
        private String name;
        private Double price;
        private Integer quantity;

    }
}
