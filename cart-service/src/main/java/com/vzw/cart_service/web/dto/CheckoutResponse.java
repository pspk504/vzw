package com.vzw.cart_service.web.dto;





public class CheckoutResponse {

    private String message;
    private Long orderId;
    private String orderNumber;
    private String status;

    public CheckoutResponse(String message,
                            Long orderId,
                            String orderNumber,
                            String status) {
        this.message = message;
        this.orderId = orderId;
        this.orderNumber = orderNumber;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public String getStatus() {
        return status;
    }
}
