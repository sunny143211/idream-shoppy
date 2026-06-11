package com.shopping.idreamshoppy.service.order;

import java.util.List;

import com.shopping.idreamshoppy.dto.OrderDto;
import com.shopping.idreamshoppy.model.Order;

public interface IOrderService {
    Order placeOrder(Long userId);
    OrderDto getOrder(Long orderId);
    List<OrderDto> getUserOrders(Long userId);
}
