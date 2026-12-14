package com.mystic.yfmeditorbackend.card.infrastructure.out.binary.unpacking;

public record CardPasswordCostData(
        String password,
        int starchipCost
) {
}
