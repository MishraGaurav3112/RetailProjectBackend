package com.learning.Retailproject.io;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class PaymentDetails {

    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String razorPaySignature;
   private PaymentStatus status;

    public enum PaymentStatus{
        PENDING, COMPLETED, FAILED
    }
}
