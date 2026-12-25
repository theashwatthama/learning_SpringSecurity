package com.SpringSecurity.SecurityPractice.controllers;

import com.SpringSecurity.SecurityPractice.entities.enums.SubscriptionPlan;
import com.SpringSecurity.SecurityPractice.services.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @GetMapping("/free")
    @PreAuthorize("@subscriptionService.hasAccess('FREE')")
    public String freeContent(){
        return "Welcome to Free Content";
    }

    @GetMapping("/basic")
    @PreAuthorize("@subscriptionService.hasAccess('BASIC')")
    public String basicContent(){
        return "Welcome to Basic Content";
    }

    @GetMapping("/premium")
    @PreAuthorize("@subscriptionService.hasAccess('PREMIUM')")
    public String premiumContent(){
        return "Welcome to Premium Content";
    }

    @PutMapping("/users/{userId}/plan")
    @PreAuthorize("hasRole('ADMIN')")
    public String changePlan(@PathVariable Long userId, @RequestParam SubscriptionPlan plan){
        subscriptionService.changePlan(userId,plan);
        return "Subscription updated successfully";
    }



}
