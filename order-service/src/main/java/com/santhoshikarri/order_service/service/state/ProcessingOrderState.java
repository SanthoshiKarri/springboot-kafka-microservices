package com.santhoshikarri.order_service.service.state;

import com.santhoshikarri.order_service.entity.Order;
import com.santhoshikarri.order_service.entity.OrderStatus;

public class ProcessingOrderState implements OrderState{

    @Override
    public void handleStateChange(Order order) {
        order.setStatus(OrderStatus.SHIPPING.getLabel());
    }
}
