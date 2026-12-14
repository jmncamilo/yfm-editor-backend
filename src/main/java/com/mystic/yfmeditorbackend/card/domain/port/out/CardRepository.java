package com.mystic.yfmeditorbackend.card.domain.port.out;

import com.mystic.yfmeditorbackend.card.domain.model.Card;

public interface CardRepository {
//    Card save(Card card);
    Card findById(int id);
}