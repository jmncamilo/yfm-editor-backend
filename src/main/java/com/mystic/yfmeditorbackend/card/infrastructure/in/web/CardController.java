package com.mystic.yfmeditorbackend.card.infrastructure.in.web;

import com.mystic.yfmeditorbackend.card.domain.model.Card;
import com.mystic.yfmeditorbackend.card.domain.port.in.FindCardsUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/card")
public class CardController {
    private final FindCardsUseCase findCardsUseCase;

    public CardController(FindCardsUseCase findCardsUseCase) {
        this.findCardsUseCase = findCardsUseCase;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable int id) {
        Card cardFounded = findCardsUseCase.findCardById(id);

        if (cardFounded == null) {
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> response = Map.of(
                "name", cardFounded.getName(),
                "atk", cardFounded.getAtk(),
                "dfd", cardFounded.getDfd()
        );

        return ResponseEntity.ok(response);
    }
}
