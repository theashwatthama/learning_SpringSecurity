package com.SpringSecurity.SecurityPractice.services;

import com.SpringSecurity.SecurityPractice.entities.User;
import com.SpringSecurity.SecurityPractice.entities.enums.SubscriptionPlan;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final UserService userService;

    public boolean hasAccess(String requiredPlan){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication==null || !authentication.isAuthenticated()){
            return false;
        }
        if(!(authentication.getPrincipal() instanceof User user)){
            return false;
        }
        SubscriptionPlan userPlan = user.getSubscriptionPlan();

        SubscriptionPlan minimumPlan = SubscriptionPlan.valueOf(requiredPlan);
        return userPlan.getLevel()>= minimumPlan.getLevel();
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void changePlan(Long userId,SubscriptionPlan plan){
        User user = userService.getUserById(userId);
        user.setSubscriptionPlan(plan);
        user.setSessionLimitCount(plan.getSessionLimitCount());
        userService.save(user);
    }

}
