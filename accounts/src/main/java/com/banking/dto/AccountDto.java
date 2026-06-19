package com.banking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(
        name = "Account",
        description = "Schema to hold account and Account information"
)
public class AccountDto {

    @NotNull(message = "Account number can not be null")
    private Long accountNumber;

    @NotBlank(message = "AccountAddress can not be null or empty")
    private String accountType;

    @NotEmpty(message = "Branch name can not be null or empty")
    private String branchAddress;

}
