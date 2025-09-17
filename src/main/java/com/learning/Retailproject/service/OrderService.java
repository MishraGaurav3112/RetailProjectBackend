package com.learning.Retailproject.service;

import com.learning.Retailproject.io.OrderedRequest;
import com.learning.Retailproject.io.OrderedResponse;
import com.learning.Retailproject.io.PaymentVerificationRequest;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;

@Service
public interface OrderService {

//    OrderedResponse createOrder(OrderedRequest request);
//
//    void deleteOrder(String orderId);
//
//    List<OrderedResponse> getLatestOrders();
//
//
//    OrderService verifyPayment(PaymentVerificationRequest request);

    OrderedResponse createOrder(OrderedRequest request);

    void deleteOrder(String orderId);

    List<OrderedResponse> getLatestOrders();

    OrderedResponse verifyPayment(PaymentVerificationRequest request); // fix return type

    Double sumSalesByDate(LocalDate date);

    Long countByOrderDate(LocalDate date);

    List<OrderedResponse> findRecentOrders();
}
