package com.gaya_ecommerce.dto;

import com.gaya_ecommerce.entity.Address;
import com.gaya_ecommerce.entity.Customer;
import com.gaya_ecommerce.entity.Order;
import com.gaya_ecommerce.entity.OrderItem;
import lombok.Data;

import java.util.Set;

@Data
public class Purshase {

//    customer order and items billing add and shipping add
    private Customer customer;
    private Order order;
    private Address shippingAddress;
    private Address billingAddress;
    private Set<OrderItem> orderItems;
}
