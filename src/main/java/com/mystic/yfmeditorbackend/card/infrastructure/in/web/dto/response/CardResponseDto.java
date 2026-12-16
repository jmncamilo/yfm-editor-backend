package com.mystic.yfmeditorbackend.card.infrastructure.in.web.dto.response;

public record CardResponseDto(
        int id,
        String name,
        int nameLength,
        int atk,
        int dfd,
        int level,
        String type,
        String attribute,
        String primaryGuardianStar,
        String secondaryGuardianStar,
        String description,
        int descriptionLength,
        byte[] bigArtwork,
        byte[] smallArtwork,
        String password,
        int starchipCost
) {
}
