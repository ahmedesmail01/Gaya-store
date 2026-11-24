package com.gaya_ecommerce.controller;

import com.gaya_ecommerce.dto.Purshase;
import com.gaya_ecommerce.dto.PurshaseResponse;
import com.gaya_ecommerce.services.CheckoutService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("http://localhost:4200")
@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {

    CheckoutService checkoutService;

    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping("/purshase")
    PurshaseResponse placeOrder(@Valid @RequestBody Purshase purshase){
        return checkoutService.placeOrder(purshase);
    }
}
