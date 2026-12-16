package com.mystic.yfmeditorbackend.card.infrastructure.in.web;

import com.mystic.yfmeditorbackend.card.infrastructure.in.web.dto.response.CardNameResponseDto;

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
}
