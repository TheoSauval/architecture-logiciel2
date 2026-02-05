package com.tp.accountservice.dto;

import lombok.Data;
import java.util.List;

@Data
public class AccountDTO {
    private Long id;
    private String name;
    private String email;
    private Integer solde;
    // Ces listes seront remplies par les appels aux autres services
    private List<Object> cards;
    private List<Object> loans;
}