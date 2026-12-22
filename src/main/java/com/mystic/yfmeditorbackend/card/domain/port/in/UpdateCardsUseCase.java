package com.mystic.yfmeditorbackend.card.domain.port.in;

import com.mystic.yfmeditorbackend.card.domain.model.Card;

import java.util.List;

public interface UpdateCardsUseCase {
    void updateCards(String sessionId, List<Card> cards); // TODO: it would be UpdateCardCommand
}
