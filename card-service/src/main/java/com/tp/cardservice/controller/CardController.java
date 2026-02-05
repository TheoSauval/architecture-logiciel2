package com.tp.cardservice.controller;

import com.tp.cardservice.entity.Card;
import com.tp.cardservice.repository.CardRepository;
import com.tp.cardservice.client.AccountClient;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/cards")
public class CardController {
    private final CardRepository cardRepository;
    private final AccountClient accountClient;

    public CardController(CardRepository cardRepository, AccountClient accountClient) {
        this.cardRepository = cardRepository;
        this.accountClient = accountClient;
    }

    @PostMapping
    public Card createCard(@RequestBody Card card) {
        if (!accountClient.exists(card.getAccountId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte inexistant");
        }
        return cardRepository.save(card);
    }

    @GetMapping("/account/{accountId}")
    public List<Card> getCardsByAccount(@PathVariable Long accountId) {
        return cardRepository.findByAccountId(accountId);
    }
}