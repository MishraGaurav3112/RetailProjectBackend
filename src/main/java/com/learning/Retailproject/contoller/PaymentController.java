package com.learning.Retailproject.contoller;

import com.learning.Retailproject.io.OrderedResponse;
import com.learning.Retailproject.io.PaymentRequest;
import com.learning.Retailproject.io.PaymentVerificationRequest;
import com.learning.Retailproject.io.RazorpayOrderResponse;
import com.learning.Retailproject.service.OrderService;
import com.learning.Retailproject.service.RazorpayService;
import com.razorpay.RazorpayException;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final RazorpayService razorpayService;
    private final OrderService orderService;

    @PostMapping("/create-order")
    @ResponseStatus(HttpStatus.CREATED)
    public RazorpayOrderResponse createRazorpayOrder(@RequestBody PaymentRequest request) throws RazorpayException{
        return  razorpayService.createOrder(request.getAmount(), request.getCurrency());
    }

//    @PostMapping("/verify")
//    public OrderService verifyPayment(@RequestBody PaymentVerificationRequest request){
//        return orderService.verifyPayment(request);
//    }

    @PostMapping("/verify")
    public OrderedResponse verifyPayment(@RequestBody PaymentVerificationRequest request) {
        return orderService.verifyPayment(request);
    }



}
