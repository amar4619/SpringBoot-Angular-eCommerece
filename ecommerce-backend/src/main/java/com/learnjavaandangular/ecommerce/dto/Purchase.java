package com.learnjavaandangular.ecommerce.dto;

import java.util.Set;

import com.learnjavaandangular.ecommerce.entity.Address;
import com.learnjavaandangular.ecommerce.entity.Customer;
import com.learnjavaandangular.ecommerce.entity.Order;
import com.learnjavaandangular.ecommerce.entity.OrderItem;

import lombok.Data;

@Data
public class Purchase {

    private Customer customer;
    private Address shippingAddress;
    private Address billingAddress;
    private Order order;
    private Set<OrderItem> orderItems;
}
