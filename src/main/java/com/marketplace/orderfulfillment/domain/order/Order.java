package com.marketplace.orderfulfillment.domain.order;

public class Order {
    private OrderStatus status;
    private String failureReason;

    public Order() {
        this.status = OrderStatus.CREATED;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void validate() {
        if (status != OrderStatus.CREATED) {
            throw new IllegalStateException("Order is not in CREATED state");
        }
        status = OrderStatus.VALIDATED;
    }

    public void pay() {
        if (status != OrderStatus.VALIDATED) {
            throw new IllegalStateException("Order is not in VALIDATED state");
        }
        status = OrderStatus.PAID;
    }

    public void fail(String reason) {
        if (status == OrderStatus.CREATED || status == OrderStatus.VALIDATED || status == OrderStatus.PAID) {
            status = OrderStatus.FAILED;
            this.failureReason = reason;
        } else {
            throw new IllegalStateException("Order is not in PAID or VALIDATED state");
        }
    }

    public void ship() {
        if (status != OrderStatus.PAID) {
            throw new IllegalStateException("Order is not in PAID state");
        }
        status = OrderStatus.SHIPPING;
    }

    public void complete() {
        if (status != OrderStatus.SHIPPING) {
            throw new IllegalStateException("Order is not in SHIPPING state");
        }
        status = OrderStatus.COMPLETED;
    }
}
