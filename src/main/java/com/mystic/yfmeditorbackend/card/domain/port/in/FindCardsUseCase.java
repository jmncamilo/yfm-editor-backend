package com.mystic.yfmeditorbackend.card.domain.port.in;

import com.mystic.yfmeditorbackend.card.domain.model.Card;

import java.util.List;

public interface FindCardsUseCase {
    List<String> findAllCards();
    Card findCardById(int id);
}
