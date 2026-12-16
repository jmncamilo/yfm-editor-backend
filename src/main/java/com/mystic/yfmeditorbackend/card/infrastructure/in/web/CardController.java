package com.mystic.yfmeditorbackend.card.infrastructure.in.web;

import com.mystic.yfmeditorbackend.card.domain.model.Card;
import com.mystic.yfmeditorbackend.card.domain.port.in.FindCardsUseCase;
import com.mystic.yfmeditorbackend.card.infrastructure.in.web.dto.response.CardNameResponseDto;
import com.mystic.yfmeditorbackend.card.infrastructure.in.web.dto.response.CardResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cards")
public class CardController {
    private final FindCardsUseCase findCardsUseCase;

    public CardController(FindCardsUseCase findCardsUseCase) {
        this.findCardsUseCase = findCardsUseCase;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CardResponseDto> getById(@PathVariable int id) {
        Card cardFounded = findCardsUseCase.findCardById(id);

        CardResponseDto cardResponseDto = CardWebMapper.toCardResponse(cardFounded);

        return ResponseEntity.ok(cardResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<CardNameResponseDto>> getAllCards() {
        List<String> cardNames = findCardsUseCase.findAllCards();

        List<CardNameResponseDto> cardNameResponseDtos = CardWebMapper.toNameResponseList(cardNames);

        return ResponseEntity.ok(cardNameResponseDtos);
    }
}
