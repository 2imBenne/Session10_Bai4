package com.session10_bai4.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.session10_bai4.entity.Order;
import com.session10_bai4.entity.Promotion;
import com.session10_bai4.exception.BusinessException;
import com.session10_bai4.repository.OrderRepository;
import com.session10_bai4.repository.PromotionRepository;

@Service
public class PromotionService {

    private static final Logger logger = LoggerFactory.getLogger(PromotionService.class);

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    public PromotionService(PromotionRepository promotionRepository, OrderRepository orderRepository) {
        this.promotionRepository = promotionRepository;
        this.orderRepository = orderRepository;
    }

    public Promotion createPromotion(Promotion promotion) {
        logger.info("Tạo mới khuyến mãi: code={}", promotion.getCode());
        return promotionRepository.save(promotion);
    }

    public Order applyPromotion(Long orderId, String promoCode) {
        logger.info("Áp dụng mã khuyến mãi: orderId={}, promoCode={}", orderId, promoCode);

        if ("CRASH".equals(promoCode)) {
            throw new NullPointerException("Simulated system crash");
        }

        if ("EXPIRED".equals(promoCode)) {
            throw new BusinessException("PROMO_INVALID", "Mã khuyến mãi đã hết hạn hoặc bị vô hiệu hóa");
        }

        Promotion promotion = promotionRepository.findByCode(promoCode)
                .orElseThrow(() -> new BusinessException("PROMO_INVALID", "Mã khuyến mãi không tồn tại: " + promoCode));

        if (!Boolean.TRUE.equals(promotion.getIsActive())) {
            throw new BusinessException("PROMO_INVALID", "Mã khuyến mãi đã bị vô hiệu hóa: " + promoCode);
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new BusinessException("PROMO_INVALID", "Đơn hàng không tồn tại: " + orderId));

        double discountAmount = order.getTotalAmount() * promotion.getDiscountPercent() / 100.0;
        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(order.getTotalAmount() - discountAmount);

        logger.info("Áp dụng thành công: discountAmount={}, finalAmount={}", order.getDiscountAmount(), order.getFinalAmount());
        return orderRepository.save(order);
    }
}
