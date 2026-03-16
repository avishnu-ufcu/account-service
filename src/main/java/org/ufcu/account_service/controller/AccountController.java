package org.ufcu.account_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.ufcu.account_service.dto.AccountRequestDTO;
import org.ufcu.account_service.dto.AccountResponseDTO;
import org.ufcu.account_service.services.AccountService;

@RestController
@RequestMapping("/api/v1/onboarding/retail/account")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping("/create")
    public ResponseEntity<AccountResponseDTO> openAccount(@Valid @RequestBody AccountRequestDTO requestDTO) {
        AccountResponseDTO response = accountService.openAccount(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
