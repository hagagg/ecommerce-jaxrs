package com.hagag.ecommercejaxrs.dto;

public class OrderRequestDto {

    private Long productId;
    private Integer quantity;

    public OrderRequestDto() {
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
