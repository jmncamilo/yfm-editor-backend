package com.mystic.yfmeditorbackend.card.infrastructure.in.web;

import com.mystic.yfmeditorbackend.card.domain.model.Card;
import com.mystic.yfmeditorbackend.card.domain.port.in.FindCardsUseCase;
import com.mystic.yfmeditorbackend.card.infrastructure.in.web.dto.response.CardNameResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cards")
public class CardController {
    private final FindCardsUseCase findCardsUseCase;

    public CardController(FindCardsUseCase findCardsUseCase) {
        this.findCardsUseCase = findCardsUseCase;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable int id) {
        Card cardFounded = findCardsUseCase.findCardById(id);

        // TESTING
        // TODO: create dto to response
        Map<String, Object> response = new HashMap<>();
        response.put("NAME", cardFounded.getName());
        response.put("ATK", cardFounded.getAtk());
        response.put("DFD", cardFounded.getDfd());
        response.put("PASSWORD", cardFounded.getPassword());
        response.put("COST", cardFounded.getStarchipCost());
        response.put("PRIMARY GUARDIAN STAR", cardFounded.getPrimaryGuardianStar());
        response.put("SECONDARY GUARDIAN STAR", cardFounded.getSecondaryGuardianStar());
        response.put("LEVEL", cardFounded.getLevel());
        response.put("DESCRIPTION", cardFounded.getDescription());
        response.put("CARD NUMBER", cardFounded.getId());
        response.put("ATTRIBUTE", cardFounded.getAttribute());
        response.put("TYPE", cardFounded.getType());
        response.put("BIG CARD ART", cardFounded.getBigArtwork());
        response.put("SMALL CARD ART", cardFounded.getSmallArtwork());

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<CardNameResponseDto>> getAllCards() {
        List<String> cardNames = findCardsUseCase.findAllCards();
        
        List<CardNameResponseDto> cardNameResponseDtos = CardWebMapper.toNameResponseList(cardNames);

        return ResponseEntity.ok(cardNameResponseDtos);
    }
}
