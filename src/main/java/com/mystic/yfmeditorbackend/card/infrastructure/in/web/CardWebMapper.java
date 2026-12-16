package com.mystic.yfmeditorbackend.card.infrastructure.in.web;

import com.mystic.yfmeditorbackend.card.domain.model.Card;
import com.mystic.yfmeditorbackend.card.infrastructure.in.web.dto.response.CardNameResponseDto;
import com.mystic.yfmeditorbackend.card.infrastructure.in.web.dto.response.CardResponseDto;

import java.util.List;
import java.util.stream.IntStream;

public final class CardWebMapper {
    private CardWebMapper() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static CardNameResponseDto toNameResponse(int id, String cardName) {
        return new CardNameResponseDto(id, cardName);
    }

    public static List<CardNameResponseDto> toNameResponseList(List<String> cardNames) {
        return IntStream.range(0, cardNames.size())
                .mapToObj(i -> toNameResponse(i + 1, cardNames.get(i)))
                .toList();
    }

    public static CardResponseDto toCardResponse(Card card) {
        return new CardResponseDto(
                card.getId(),
                card.getName(),
                card.getName().length(),
                card.getAtk(),
                card.getDfd(),
                card.getLevel(),
                card.getType().name(),
                card.getAttribute().name(),
                card.getPrimaryGuardianStar().name(),
                card.getSecondaryGuardianStar().name(),
                card.getDescription(),
                card.getDescription().length(),
                card.getBigArtwork(),
                card.getSmallArtwork(),
                card.getPassword(),
                card.getStarchipCost()
        );
    }
}
