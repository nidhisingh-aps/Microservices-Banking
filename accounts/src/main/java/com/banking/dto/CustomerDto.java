package com.banking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Schema(
        name = "Customer",
        description = "Schema to hold customer and Account information"
)
public class CustomerDto {

  @Schema(
          description = "Name of the Customer of the Bank"
  )

    @NotEmpty(message = "Name can not be null or empty")
    @Size(min = 5, max = 50,message = "The length of the customer name should be between 5 to 50")
    private String name;


    @Schema(
            description = "Email address of the Customer",example = "bikesh@kumar.com"
    )
    @NotEmpty(message = "Email can not be null or empty")
    @Email(message = "Email address should be valid value")
    private String email;

    @Schema(
            description = "Mobile Number of the Customer",example = "1234567890"
    )

    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digit")
    private String mobile;

    @Schema(
            description = "Account Detail of the Customer"
    )

    private AccountDto accountDto;
}
