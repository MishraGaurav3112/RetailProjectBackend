package com.learning.Retailproject.io;


import com.learning.Retailproject.entity.OrderedItemEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.type.descriptor.java.DoublePrimitiveArrayJavaType;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderedRequest {

    private String customerName;
    private String phoneNumber;
    private List<OrderedItemRequest> cartItems;
    private Double subtotal;
    private Double tax;
    private Double grandTotal;
    private String paymentMethod;


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class OrderedItemRequest{
        private String itemId;
        private String name;
        private Double price;
        private Integer quantity;

    }

}
