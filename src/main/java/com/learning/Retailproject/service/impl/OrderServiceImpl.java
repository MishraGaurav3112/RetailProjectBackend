package com.learning.Retailproject.service.impl;

import com.learning.Retailproject.entity.OrderedEntity;
import com.learning.Retailproject.entity.OrderedItemEntity;
import com.learning.Retailproject.io.*;
import com.learning.Retailproject.repository.OrderedEntityRepository;
import com.learning.Retailproject.repository.OrderedItemEntityRepository;
import com.learning.Retailproject.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;


import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl  implements OrderService {

private final OrderedEntityRepository orderedEntityRepository;

    @Override
    public OrderedResponse createOrder(OrderedRequest request) {
      OrderedEntity newOrder = convertToOrderEntity(request);

        PaymentDetails paymentDetails = new PaymentDetails();
        paymentDetails.setStatus(newOrder.getPaymentMethod() == PaymentMethod.CASH?
                PaymentDetails.PaymentStatus.COMPLETED : PaymentDetails.PaymentStatus.PENDING);

        newOrder.setPaymentDetails(paymentDetails);

        List<OrderedItemEntity> orderItems = request.getCartItems().stream()
                .map(this::convertToOrderItemEntity)
                .collect(Collectors.toList());
        newOrder.setItemEntities(orderItems);

        newOrder = orderedEntityRepository.save(newOrder);

       return convertToResponse(newOrder);


    }

    private OrderedResponse convertToResponse(OrderedEntity newOrder) {
       return OrderedResponse.builder()
                .orderId(newOrder.getOrderId())
                .customerName(newOrder.getCustomerName())
                .phoneNumber(newOrder.getPhoneNumber())
                .subtotal(newOrder.getSubtotal())
                .tax(newOrder.getTax())
                .grandTotal(newOrder.getGrandTotal())
                .paymentMethod(newOrder.getPaymentMethod())
                .items(newOrder.getItemEntities().stream()
                        .map(this::convertToItemResponse)
                        .collect(Collectors.toList()))
                .paymentDetails(newOrder.getPaymentDetails())
                .createdAt(newOrder.getCreatedAt())
                .build();
    }

    private OrderedResponse.OrderedItemResponse convertToItemResponse(OrderedItemEntity orderedItemEntity) {
       return OrderedResponse.OrderedItemResponse
                .builder()
                .itemId(orderedItemEntity.getItemId())
                .name(orderedItemEntity.getName())
                .price(orderedItemEntity.getPrice())
                .quantity(orderedItemEntity.getQuantity())
                .build();

    }

    private OrderedItemEntity convertToOrderItemEntity(OrderedRequest.OrderedItemRequest orderedItemRequest) {
      return   OrderedItemEntity.builder()
                .itemId(orderedItemRequest.getItemId())
                .name(orderedItemRequest.getName())
                .price(orderedItemRequest.getPrice())
                .quantity(orderedItemRequest.getQuantity())
                .build();

    }

    private OrderedEntity convertToOrderEntity(OrderedRequest request) {
    return  OrderedEntity.builder()
           .customerName(request.getCustomerName())
           .phoneNumber(request.getPhoneNumber())
           .subtotal(request.getSubtotal())
           .tax(request.getTax())
           .grandTotal(request.getGrandTotal())
           .paymentMethod(PaymentMethod.valueOf(request.getPaymentMethod()))
           .build();

    }

    @Override
    public void deleteOrder(String orderId) {
        OrderedEntity existingOrder = orderedEntityRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Order not Found"));

        orderedEntityRepository.delete(existingOrder);
    }


    @Override
    public List<OrderedResponse> getLatestOrders() {
        return orderedEntityRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

//    @Override
//    public OrderService verifyPayment(PaymentVerificationRequest request) {
//         OrderedEntity existingOrder = orderedEntityRepository.findByOrderId(request.getOrderId()).orElseThrow(
//                () ->new RuntimeException("Order Not Found"));
//
//         if(!verifyrazorpaySignature(request.getRazorpayOrderId(),
//        request.getRazorpayPaymentId(),
//        request.getRazorpaySignature())){
//
//             throw new RuntimeException("Payment verification failed");
//
//        }
//         PaymentDetails paymentDetails = existingOrder.getPaymentDetails();
//         paymentDetails.setRazorpayPaymentId(request.getRazorpayPaymentId());
//         paymentDetails.setRazorpayOrderId(request.getRazorpayOrderId());
//         paymentDetails.setRazorPaySignature(request.getRazorpaySignature());
//         paymentDetails.setStatus(PaymentDetails.PaymentStatus.COMPLETED);
//
//         existingOrder = orderedEntityRepository.save(existingOrder);
//         return (OrderService) convertToResponse(existingOrder);
//
//
//    }


    @Override
    public OrderedResponse verifyPayment(PaymentVerificationRequest request) {
        OrderedEntity existingOrder = orderedEntityRepository.findByOrderId(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order Not Found"));

        if (!verifyrazorpaySignature(
                request.getRazorpayOrderId(),
                request.getRazorpayPaymentId(),
                request.getRazorpaySignature())) {
            throw new RuntimeException("Payment verification failed");
        }

        PaymentDetails paymentDetails = existingOrder.getPaymentDetails();
        paymentDetails.setRazorpayPaymentId(request.getRazorpayPaymentId());
        paymentDetails.setRazorpayOrderId(request.getRazorpayOrderId());
        paymentDetails.setRazorPaySignature(request.getRazorpaySignature());
        paymentDetails.setStatus(PaymentDetails.PaymentStatus.COMPLETED);

        existingOrder = orderedEntityRepository.save(existingOrder);

        return convertToResponse(existingOrder);
    }

    @Override
    public Double sumSalesByDate(LocalDate date) {
      return orderedEntityRepository.sumSalesByDate(date);
    }

    @Override
    public Long countByOrderDate(LocalDate date) {
      return orderedEntityRepository.countByOrderDate(date);
    }

//    @Override
//    public List<OrderedResponse> findRecentOrders() {
//     return    orderedEntityRepository.findRecentOrders(PageRequest.of(0,5))
//                .stream().map(orderedEntity -> convertToResponse(orderedEntity))
//                .collect(Collectors.toList());
//    }

    @Override
    public List<OrderedResponse> findRecentOrders() {
        return orderedEntityRepository.findRecentOrders(PageRequest.of(0,5))
                .stream()
                .map(orderedEntity -> convertToResponse(orderedEntity))
                .collect(Collectors.toList());
    }



    private boolean verifyrazorpaySignature(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature) {
        return true;
    }
}
