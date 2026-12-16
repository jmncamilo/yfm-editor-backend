package com.mystic.yfmeditorbackend.card.application.service;

import com.mystic.yfmeditorbackend.card.domain.model.Card;
import com.mystic.yfmeditorbackend.card.domain.port.in.FindCardsUseCase;
import com.mystic.yfmeditorbackend.card.domain.port.out.CardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardService implements FindCardsUseCase {
    private final CardRepository cardRepository;

    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    @Override
    public List<String> findAllCards() {
        return cardRepository.findAll();
    }

    @Override
    public Card findCardById(int id) {
        return cardRepository.findById(id);
    }
}
