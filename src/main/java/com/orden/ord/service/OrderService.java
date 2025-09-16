package com.orden.ord.service;

import com.orden.ord.dto.OrderDto;
import com.orden.ord.emnums.EstatusOrder;

public interface OrderService {
	
	public OrderDto addOrder(OrderDto model);
	
	public OrderDto getOrderById(Long orderId);
	
	public String changeStatusOrder(Long OrderId, EstatusOrder estatusOrder);
	
}
