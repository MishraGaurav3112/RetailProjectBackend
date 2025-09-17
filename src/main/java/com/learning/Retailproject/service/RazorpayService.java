package com.learning.Retailproject.service;

import com.learning.Retailproject.io.RazorpayOrderResponse;
import com.razorpay.RazorpayException;
import org.springframework.stereotype.Service;



public interface RazorpayService {

     RazorpayOrderResponse createOrder(Double amount, String currency) throws RazorpayException;
}
