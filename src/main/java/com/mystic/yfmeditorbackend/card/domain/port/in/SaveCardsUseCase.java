package com.mystic.yfmeditorbackend.card.domain.port.in;

import com.mystic.yfmeditorbackend.card.domain.model.Card;

import java.util.List;

public interface SaveCardsUseCase {
    void saveCards(String sessionId, List<Card> cards);
}
