package com.learnjavaandangular.ecommerce.service;

import com.learnjavaandangular.ecommerce.dto.Purchase;
import com.learnjavaandangular.ecommerce.dto.PurchaseResponse;

public interface CheckoutService {

        PurchaseResponse placeOrder(Purchase purchase);
}
