package com.banking.cards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
@Schema(
        name = "Cards",
        description = "Schema to hold Cards information"
)
public class CardsDto {

    @NotEmpty(message = "Mobile number can not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digit")
    @Schema(
            description = "Mobile Number of the Customer",example = "7700072319"
    )
    private String mobileNumber;


    @NotEmpty(message = "Card number can not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{12})", message = "Card number must be 12 digit")
    @Schema(
            description = "Card Number of the Customer",example = "100646930351"
    )
    private String cardNumber;

    @NotEmpty(message = "Card Type can not be null or empty")
    @Schema(
            description = "Type of the Cards",example = "Credit Cards"
    )
    private String cardType;

    @Positive(message = "Total card limit should be grater then zero")
    @Schema(
            description = "Total amount limit available against a card",example = "100000"
    )
    private int totalLimit;

    @PositiveOrZero(message = "Total amount used should be equal or grater then zero")
    @Schema(
            description = "Total amount used by a customer",example = "1000"
    )
    private int amountUsed;

    @PositiveOrZero(message = "Total available amount should be equal or grater then zero")
    @Schema(
            description = "Total available amount against a card",example = "90000"
    )
    private int availableAmount;
}
