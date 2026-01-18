package com.marketplace.orderfulfillment.application.order;

import com.marketplace.orderfulfillment.domain.order.Order;

public class OrderApplicationService {
    public void validateOrder(Order order) {
        order.validate();
    }

    public void payOrder(Order order) {
        order.pay();
    }

    public void shipOrder(Order order) {
        order.ship();
    }

    public void completeOrder(Order order) {
        order.complete();
    }

    public void failOrder(Order order, String reason) {
        order.fail(reason);
    }
}
