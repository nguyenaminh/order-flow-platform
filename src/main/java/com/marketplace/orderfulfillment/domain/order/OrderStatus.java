package com.marketplace.orderfulfillment.domain.order;

public enum OrderStatus {
    CREATED,
    VALIDATED,
    PAID,
    SHIPPING,
    COMPLETED,
    CANCELLED,
    FAILED
}
