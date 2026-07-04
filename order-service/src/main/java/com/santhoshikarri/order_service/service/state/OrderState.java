package com.santhoshikarri.order_service.service.state;

import com.santhoshikarri.order_service.entity.Order;

public interface OrderState {
    void handleStateChange(Order order);
}
