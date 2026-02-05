package com.tp.accountservice.controller;

import com.tp.accountservice.entity.Account;
import com.tp.accountservice.repository.AccountRepository;
import com.tp.accountservice.dto.AccountDTO;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountRepository repository;
    private final RestTemplate restTemplate;

    public AccountController(AccountRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    // Créer un compte
    @PostMapping
    public Account create(@RequestBody Account account) {
        return repository.save(account);
    }

    // Récupérer un compte par ID (Utilisé par card-service pour la validation)
    @GetMapping("/{id}")
    public Account getById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // Récupération complète (Compte + Cartes + Prêts) - OBJECTIF DU TP
    @GetMapping("/full/{id}")
    public AccountDTO getFullAccount(@PathVariable Long id) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        AccountDTO dto = new AccountDTO();
        dto.setId(account.getId());
        dto.setName(account.getName());
        dto.setEmail(account.getEmail());
        dto.setSolde(account.getSolde());

        try {
            // Appel vers card-service
            List<Object> cards = restTemplate.getForObject("http://card-service/cards/account/" + id, List.class);
            dto.setCards(cards);

            // Appel vers loans-service
            List<Object> loans = restTemplate.getForObject("http://loans-service/loans/account/" + id, List.class);
            dto.setLoans(loans);
        } catch (Exception e) {
            // En cas d'erreur de communication, on retourne les listes vides
        }

        return dto;
    }
}