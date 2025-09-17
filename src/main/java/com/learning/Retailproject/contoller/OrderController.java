//package com.learning.Retailproject.contoller;
//
//import com.learning.Retailproject.io.OrderedRequest;
//import com.learning.Retailproject.io.OrderedResponse;
//import com.learning.Retailproject.service.OrderService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/orders")
//@RequiredArgsConstructor
//public class OrderController {
//
//    private final OrderService orderService;
//
//    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
//    public OrderedResponse createdOrder(@RequestBody OrderedRequest request){
//        return orderService.createOrder(request);
//    }
//
//    @DeleteMapping("/{orderId}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    public void deleteOrder(@PathVariable String orderId){
//       orderService.deleteOrder(orderId);
//    }
//
//    @GetMapping("/latest")
//    public List<OrderedResponse> getLatestOrders(){
//        return orderService.getLatestOrders();
//
//    }
//
//}


package com.learning.Retailproject.contoller;

import com.learning.Retailproject.io.OrderedRequest;
import com.learning.Retailproject.io.OrderedResponse;
import com.learning.Retailproject.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderedResponse createdOrder(@Valid @RequestBody OrderedRequest request){
        return orderService.createOrder(request);
    }

    @DeleteMapping("/{orderId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrder(@PathVariable String orderId){

        orderService.deleteOrder(orderId);
    }

    @GetMapping("/latest")
    public List<OrderedResponse> getLatestOrders(){

        return orderService.getLatestOrders();
    }
}