package com.gaya_ecommerce.services;


import com.gaya_ecommerce.dao.CustomerRepository;
import com.gaya_ecommerce.dao.ProductRepository;
import com.gaya_ecommerce.dto.Purshase;
import com.gaya_ecommerce.dto.PurshaseResponse;
import com.gaya_ecommerce.entity.Customer;
import com.gaya_ecommerce.entity.Order;
import com.gaya_ecommerce.entity.OrderItem;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private CustomerRepository customerRepository;
    private ProductRepository productRepository;

    public CheckoutServiceImpl(CustomerRepository customerRepository,  ProductRepository productRepository) {
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }


    @Override
    @Transactional
    public PurshaseResponse placeOrder(Purshase purshase) {

//        retrive the order from the dto
        Order order = purshase.getOrder();
        BigDecimal totalPrice = BigDecimal.ZERO;
        int totalQuantity = 0;


//        generate tracking uuid
        String orderTrackingNumber = generateOrderTrackingNumber();
        order.setOrderTrackingNumber(orderTrackingNumber);

//        populate the billing address and the shipping address
        order.setShippingAddress(purshase.getShippingAddress());
        order.setBillingAddress(purshase.getBillingAddress());

//        populate items yo the order
        Set<OrderItem> orderItems = purshase.getOrderItems();
//        orderItems.forEach(order::add);

//        orderItems.forEach(item -> {
//            long productId = item.getProductId();
//            if (!productRepository.existsById(productId)){
//                throw new IllegalArgumentException( "Product with ID " + productId + " does not exist.");
//            }
//            order.add(item);
//        });

        for (OrderItem item : purshase.getOrderItems()) {
            var product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Product with ID " + item.getProductId() + " does not exist."
                    ));

            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Quantity must be positive.");
            }

            // Assumes Product.unitPrice is BigDecimal.
            item.setUnitPrice(product.getUnitPrice());

            totalPrice = totalPrice.add(
                    product.getUnitPrice().multiply(
                            BigDecimal.valueOf(item.getQuantity())
                    )
            );

            totalQuantity += item.getQuantity();
            order.add(item);
        }

        order.setTotalPrice(totalPrice);
        order.setTotalQuantity(totalQuantity);
//        add the order to tge customer
        Customer customer = purshase.getCustomer();
        customer.add(order);

//        save in database
        customerRepository.save(customer);


        return new PurshaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {

        return UUID.randomUUID().toString();
    };
}
