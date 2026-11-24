package com.gaya_ecommerce.services;

import com.gaya_ecommerce.dto.Purshase;
import com.gaya_ecommerce.dto.PurshaseResponse;

public interface CheckoutService {

    PurshaseResponse placeOrder(Purshase purshase);
}
