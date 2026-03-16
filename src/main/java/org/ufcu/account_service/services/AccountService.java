package org.ufcu.account_service.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.ufcu.account_service.client.SystemApiClient;
import org.ufcu.account_service.domain.Account;
import org.ufcu.account_service.dto.AccountRequestDTO;
import org.ufcu.account_service.dto.AccountResponseDTO;
import org.ufcu.account_service.dto.SystemApiPayload;
import org.ufcu.account_service.exception.InvalidRequestException;
import org.ufcu.account_service.repository.AccountRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {

    private final AccountRepository accountRepository;
    private final SystemApiClient systemApiClient;
  //  private final CustomerServiceClient customerServiceClient; // Add this


    public AccountResponseDTO openAccount(AccountRequestDTO requestDTO) {
        // Validate request DTO
        validateAccountRequest(requestDTO);

        // Map DTO to Entity directly in service
        Account account = Account.builder()
                .caseId(requestDTO.getCaseId().trim())
                .customerId(requestDTO.getCustomerId().trim())
                .productId(requestDTO.getProductId().trim())
                .fundingMethod(requestDTO.getFundingMethod().trim())
                .initialDeposit(requestDTO.getInitialDeposit())
                .accountStatus("ACTIVE")
                .createdBy("SYSTEM") // In real application, replace with actual user info from security context
                .updatedBy("SYSTEM")
                .build();

        Account saved = accountRepository.save(account);
        log.info("Account saved to DB - accountId: {}", saved.getId());


//        // Fetch customer details from customer-service
//        CustomerDTO customerData = customerServiceClient.getCustomerByUpid(requestDTO.getCustomerId());

        // ADD: build SAPI payload and call System API
        SystemApiPayload payload = buildSystemApiPayload(requestDTO);
        log.info("SystemApiPayload built for caseId: {}", requestDTO.getCaseId());
        systemApiClient.createAccount(payload);
        log.info("SAPI called successfully for caseId: {}", requestDTO.getCaseId());


        // Map Entity to Response DTO
        return AccountResponseDTO.builder()
                .id(saved.getId())
                .caseId(saved.getCaseId())
                .customerId(saved.getCustomerId())
                .productId(saved.getProductId())
                .accountNumber(saved.getAccountNumber())
                .accountStatus(saved.getAccountStatus())
                .fundingMethod(saved.getFundingMethod())
                .initialDeposit(saved.getInitialDeposit())
                .createdAt(saved.getCreatedAt())
                .updatedAt(saved.getUpdatedAt())
                .createdBy(saved.getCreatedBy())
                .updatedBy(saved.getUpdatedBy())
                .build();
    }

    // ADD THIS METHOD
    private SystemApiPayload buildSystemApiPayload(AccountRequestDTO dto) {
        return SystemApiPayload.builder()
                .messageId(dto.getCaseId())
                .password("*********")  // move to config/vault later
                .nameFields(SystemApiPayload.NameFields.builder()
                        .email(dto.getEmail())      // see note below
                        .first(dto.getFirstName())
                        .last(dto.getLastName())
                        .street(dto.getStreet())
                        .city(dto.getCity())
                        .state(dto.getState())
                        .homePhone(dto.getPhone())
                        .occupation("MEMBER")
                        .middle("").suffix("").title("").mobilePhone("").workPhone("").workPhoneExtension("")
                        .build())
                .deviceInformation(SystemApiPayload.DeviceInformation.builder()
                        .deviceType("WEB").deviceNumber("0000")
                        .build())
                .accountFields(SystemApiPayload.AccountFields.builder()
                        .branch("99").createdAtBranch("99").createdByUser("48")
                        .memberGroup("1").type("0")
                        .warningCode(List.of(SystemApiPayload.WarningCode.builder()
                                .entryId("1").warningCode("56").build()))
                        .warningExpiration(List.of(SystemApiPayload.WarningExpiration.builder()
                                .entryId("1").warningExpiration("2027-01-01").build()))
                        .build())
                .build();
    }


    private void validateAccountRequest(AccountRequestDTO requestDTO) {
        // Validate caseId format - should be like "OB-2026-3A213C37ECE6"
        if (requestDTO.getCaseId() != null && !requestDTO.getCaseId().matches("^[A-Z0-9\\-]+$")) {
            throw new InvalidRequestException("caseId format is invalid. It should contain only uppercase letters, numbers, and hyphens (e.g., OB-2026-3A213C37ECE6)");
        }

        // Validate customerId format - should be UUID format "d33e953e-98f0-4172-9645-8703b4cabef0"
        if (requestDTO.getCustomerId() != null) {
            if (!requestDTO.getCustomerId().matches("^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$")) {
                throw new InvalidRequestException("customerId must be a valid UUID format (e.g., d33e953e-98f0-4172-9645-8703b4cabef0)");
            }
        }

        // Validate productId format - should be like "CHK-BASIC"
        if (requestDTO.getProductId() != null && !requestDTO.getProductId().matches("^[A-Z0-9\\-]+$")) {
            throw new InvalidRequestException("productId format is invalid. It should contain only uppercase letters, numbers, and hyphens (e.g., CHK-BASIC)");
        }

        // Validate fundingMethod
        if (requestDTO.getFundingMethod() != null) {
            String fundingMethod = requestDTO.getFundingMethod().toUpperCase();
            if (!fundingMethod.matches("^(NONE|CASH|CHECK|TRANSFER|WIRE|CARD)$")) {
                throw new InvalidRequestException("fundingMethod is invalid. Allowed values: NONE, CASH, CHECK, TRANSFER, WIRE, CARD");
            }
        }

        // Validate initialDeposit is not negative
        if (requestDTO.getInitialDeposit() != null && requestDTO.getInitialDeposit().signum() < 0) {
            throw new InvalidRequestException("initialDeposit cannot be negative");
        }
    }
}


