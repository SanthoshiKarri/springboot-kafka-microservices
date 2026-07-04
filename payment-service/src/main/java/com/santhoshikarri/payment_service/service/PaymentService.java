package com.santhoshikarri.payment_service.service;


import com.santhoshikarri.common_lib.dto.order.OrderEvent;
import com.santhoshikarri.payment_service.dto.PaymentDto;
import com.santhoshikarri.payment_service.entity.Payment;
import com.santhoshikarri.payment_service.entity.PaymentStatus;

public interface PaymentService {
    void createPayment(OrderEvent orderEvent);
    PaymentDto getPaymentByOrderId(String orderId);
    void updateStatusPayment(String orderId, PaymentStatus status);
    void refundPayment(String orderId);
}
