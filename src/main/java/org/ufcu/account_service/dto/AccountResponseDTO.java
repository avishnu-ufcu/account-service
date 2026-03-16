package org.ufcu.account_service.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountResponseDTO {
    private Long id;
    private String caseId;
    private String customerId;
    private String productId;
    private String accountNumber;
    private String accountStatus;
    private String fundingMethod;
    private BigDecimal initialDeposit;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
