package com.fooddelivery.model;

import java.sql.Timestamp;

public class OrderTable {

    private int orderId;
    private int userId;
    private Timestamp orderDate;
    private double totalAmount;
    private String status;
    private String paymentMethod;
    private int restaurantId;

    public OrderTable() {
    }

    public OrderTable(int orderId, int userId,
            Timestamp orderDate, double totalAmount,
            String status, String paymentMethod,
            int restaurantId) {

        this.setOrderId(orderId);
        this.setUserId(userId);
        this.setOrderDate(orderDate);
        this.setTotalAmount(totalAmount);
        this.setStatus(status);
        this.setPaymentMethod(paymentMethod);
        this.setRestaurantId(restaurantId);
    }

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public Timestamp getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

    // Generate Getters and Setters
}