package com.banking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
@Schema(
        name = "Account",
        description = "Schema to hold account and Account information"
)
public class AccountDto {

    @NotEmpty(message = "Account number can not be null or empty")
    private Long accountNumber;

    @NotEmpty(message = "AccountAddress can not be null or empty")
    private String accountType;

    @NotEmpty(message = "Branch name can not be null or empty")
    private String branchAddress;

}
