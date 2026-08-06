package com.tatame.connect.feature.subscription.controller;

import com.tatame.connect.config.annotation.CurrentUserId;
import com.tatame.connect.feature.subscription.model.dto.CheckoutRequestDto;
import com.tatame.connect.feature.subscription.model.dto.SubscriptionResponseDto;
import com.tatame.connect.feature.subscription.service.SubscriptionService;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tatame/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping("/checkout")
    public ResponseEntity<SubscriptionResponseDto> checkout(
        @CurrentUserId UUID userId,
        @RequestBody @Valid CheckoutRequestDto request
    ) {
        return ResponseEntity.ok(subscriptionService.checkout(userId, request.plano()));
    }

    @GetMapping("/me")
    public ResponseEntity<SubscriptionResponseDto> getMine(@CurrentUserId UUID userId) {
        return ResponseEntity.ok(subscriptionService.getMine(userId));
    }
}
