package com.learning.Retailproject.entity;

import com.learning.Retailproject.io.PaymentDetails;
import com.learning.Retailproject.io.PaymentMethod;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.query.Order;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tbl_order")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderedEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private String orderId;
    private String customerName;
    private String phoneNumber;
    private Double subtotal;
    private Double tax;
    private Double grandTotal;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "order_id")
    private List<OrderedItemEntity> itemEntities = new ArrayList<>();

    private LocalDateTime createdAt;

    @Embedded
    private PaymentDetails paymentDetails;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @PrePersist
    protected void onCreate(){
        this.orderId = "ORD" + System.currentTimeMillis();
        this.createdAt = LocalDateTime.now();
    }
}

//@Entity
//@Table(name = "tbl_order")
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@Builder
//public class OrderedEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String orderId;
//    private String customerName;
//    private String phoneNumber;
//    private Double subtotal;
//    private Double tax;
//    private Double grandTotal;
//
//    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<OrderedItemEntity> itemEntities = new ArrayList<>();
//
//    private LocalDateTime createdAt;
//
//    @Embedded
//    private PaymentDetails paymentDetails;
//
//    @Enumerated(EnumType.STRING)
//    private PaymentMethod paymentMethod;
//
//    @PrePersist
//    protected void onCreate(){
//        this.orderId = "ORD" + System.currentTimeMillis();
//        this.createdAt = LocalDateTime.now();
//    }
//}
//
