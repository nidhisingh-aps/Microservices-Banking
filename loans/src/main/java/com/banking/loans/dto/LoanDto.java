package com.banking.loans.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
@Schema(
        name = "Loan",
        description = "Schema to hold Loan information"
)
public class LoanDto {

    @NotEmpty(message = "Mobile number can not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digit")
    @Schema(
            description = "Mobile Number of the Customer",example = "7700072319"
    )
    private String mobileNumber;


    @NotEmpty(message = "Loan number can not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{12})", message = "Loan number must be 12 digit")
    @Schema(
            description = "Loan Number of the Customer",example = "548732457654"
    )
    private String loanNumber;

    @NotEmpty(message = "Loan Type can not be null or empty")
    @Schema(
            description = "Type of the Loan",example = "Home Loan"
    )
    private String loanType;

    @Positive(message = "Total Loan amount should be grater then zero")
    @Schema(
            description = "Total loan amount paid",example = "100000"
    )
    private int totalLoan;

    @PositiveOrZero(message = "Total amount paid should be equal or grater then zero")
    @Schema(
            description = "Total amount used by a customer",example = "1000"
    )
    private int amountPaid;

    @PositiveOrZero(message = "Total available amount should be equal or grater then zero")
    @Schema(
            description = "Total outStanding amount a loan",example = "99000"
    )
    private int autStandingAmount;
}
