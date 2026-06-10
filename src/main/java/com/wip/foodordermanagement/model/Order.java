package com.wip.foodordermanagement.model;

public class Order {
	
	private int orderId;
	private String customerName;
	private String orderDate;
	private String status;
	
	public Order() {}
	public int getOrderId() {
		return orderId;
	}
	 public void setOrderId(int orderId) {
		 this.orderId = orderId;
	 }

	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	}
	
