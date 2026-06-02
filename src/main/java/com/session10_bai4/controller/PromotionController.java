package com.session10_bai4.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.session10_bai4.dto.ApplyPromoRequest;
import com.session10_bai4.entity.Order;
import com.session10_bai4.entity.Promotion;
import com.session10_bai4.service.PromotionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/promo")
public class PromotionController {

    private final PromotionService promotionService;

    public PromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @PostMapping
    public ResponseEntity<Promotion> createPromotion(@Valid @RequestBody Promotion promotion) {
        Promotion saved = promotionService.createPromotion(promotion);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/apply")
    public ResponseEntity<Order> applyPromotion(@RequestBody ApplyPromoRequest request) {
        Order order = promotionService.applyPromotion(request.getOrderId(), request.getPromoCode());
        return ResponseEntity.ok(order);
    }
}
