package com.SpringSecurity.SecurityPractice.entities.enums;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum SubscriptionPlan {

    FREE(2,1),
    BASIC(3,2),
    PREMIUM(5,3);

    private final int sessionLimitCount;
    private final int level;

}
