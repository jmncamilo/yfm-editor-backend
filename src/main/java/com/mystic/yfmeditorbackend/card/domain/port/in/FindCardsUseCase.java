package com.mystic.yfmeditorbackend.card.domain.port.in;

import com.mystic.yfmeditorbackend.card.domain.model.Card;

public interface FindCardsUseCase {
//    List<Card> findAllCards();
    Card findCardById(int id);
}
