package com.dev.accounts.accounts.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
        name = "Customer",
        description = "Schema to hold customer & account info"
)
public class CustomerDto {

    @Schema(
            description = "Name of customer", example = "Ankit Gupta"
    )
    @NotEmpty(message = "Name cannot be null or empty")
    @Size(min=3, max=20, message = "The length of customer should be between 3 & 20 characters")
    private String name;

    @Schema(
            description = "Email of customer", example = "ankitkumar630@gmail.com"
    )
    @NotEmpty(message = "Name cannot be null or empty")
    @Email(message = "Email ID not valid")
    private String email;

    @Schema(
            description = "Phone of customer", example = "9080938145"
    )
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    private AccountsDto accountsDto;
}
