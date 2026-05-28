package com.example.mywebsite.controller;

import com.example.mywebsite.dto.OrderRequest;
import com.example.mywebsite.entity.Order;
import com.example.mywebsite.entity.OrderItem;
import com.example.mywebsite.entity.User;
import com.example.mywebsite.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository orderRepository;

    // POST /api/orders — Place new order
    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody OrderRequest req,
                                        @AuthenticationPrincipal User user) {
        String orderId = "PV" + Long.toString(System.currentTimeMillis(), 36).toUpperCase();

        Order order = Order.builder()
                .orderId(orderId)
                .user(user)
                .fullName(req.getAddress().getFullName())
                .phone(req.getAddress().getPhone())
                .addressLine1(req.getAddress().getLine1())
                .addressLine2(req.getAddress().getLine2())
                .city(req.getAddress().getCity())
                .state(req.getAddress().getState())
                .pinCode(req.getAddress().getPin())
                .paymentMode(req.getPayMode())
                .totalAmount(req.getTotal())
                .build();

        List<OrderItem> items = new ArrayList<>();
        for (var itemDto : req.getItems()) {
            items.add(OrderItem.builder()
                    .imageTitle(itemDto.getImageTitle())
                    .productName(itemDto.getProductName())
                    .productEmoji(itemDto.getProductEmoji())
                    .price(itemDto.getPrice())
                    .order(order)
                    .build());
        }
        order.setItems(items);

        orderRepository.save(order);

        return ResponseEntity.ok(Map.of(
                "message", "Order placed successfully!",
                "orderId", orderId
        ));
    }

    // GET /api/orders — Get user's orders
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getOrders(@AuthenticationPrincipal User user) {
        List<Order> orders = orderRepository.findByUserIdOrderByCreatedAtDesc(user.getId());
        List<Map<String, Object>> result = new ArrayList<>();

        for (Order o : orders) {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("id", o.getOrderId());
            map.put("status", o.getStatus());
            map.put("total", o.getTotalAmount());
            map.put("payMode", o.getPaymentMode());
            map.put("date", o.getCreatedAt().toString());

            List<Map<String, Object>> itemsList = new ArrayList<>();
            for (OrderItem item : o.getItems()) {
                itemsList.add(Map.of(
                        "imageTitle", item.getImageTitle(),
                        "productName", item.getProductName(),
                        "productEmoji", item.getProductEmoji(),
                        "price", item.getPrice()
                ));
            }
            map.put("items", itemsList);
            result.add(map);
        }

        return ResponseEntity.ok(result);
    }
}
