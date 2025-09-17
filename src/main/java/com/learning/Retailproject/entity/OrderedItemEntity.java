package com.learning.Retailproject.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbl_order_items" )
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderedItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String itemId;
    private String name;
    private Double price;
    private Integer quantity;
}


//@Entity
//@Table(name = "tbl_order_items")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class OrderedItemEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private Integer quantity;
//    private Double price;
//
//    @ManyToOne
//    @JoinColumn(name = "order_id", nullable = false)
//    private OrderedEntity order;
//
//    @ManyToOne
//    @JoinColumn(name = "item_id", nullable = false)
//    private ItemEntity item;
//}
