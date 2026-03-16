package org.ufcu.account_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRequestDTO {

    @NotBlank(message = "caseId is required")
    @Size(min = 10, max = 50, message = "caseId must be between 10 and 50 characters")
    @Pattern(regexp = "^[A-Z0-9\\-]+$", message = "caseId can only contain uppercase letters, numbers, and hyphens")
    private String caseId;

    @NotBlank(message = "customerId is required")
    @Pattern(regexp = "^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$",
            message = "customerId must be a valid UUID (e.g., d33e953e-98f0-4172-9645-8703b4cabef0)")
    private String customerId;

    @NotBlank(message = "productId is required")
    @Size(min = 3, max = 100, message = "productId must be between 3 and 100 characters")
    @Pattern(regexp = "^[A-Z0-9\\-]+$", message = "productId can only contain uppercase letters, numbers, and hyphens")
    private String productId;

    @NotBlank(message = "fundingMethod is required")
    @Size(min = 2, max = 50, message = "fundingMethod must be between 2 and 50 characters")
    private String fundingMethod;

    @NotNull(message = "initialDeposit is required")
    @DecimalMin(value = "0.0", message = "initialDeposit must be greater than or equal to 0")
    @DecimalMax(value = "999999999.99", message = "initialDeposit must not exceed 999999999.99")
    private BigDecimal initialDeposit;


    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String street;
    private String city;
    private String state;
    private String occupation;
}
