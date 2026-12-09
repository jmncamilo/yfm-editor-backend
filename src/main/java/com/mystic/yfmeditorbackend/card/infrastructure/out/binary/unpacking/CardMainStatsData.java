package com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking;

public record CardMainStatsData(
        int atk,
        int dfd,
        int secondaryGuardianStar,
        int primaryGuardianStar,
        int cardType
) {
}