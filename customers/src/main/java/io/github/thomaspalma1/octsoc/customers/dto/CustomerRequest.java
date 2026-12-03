package io.github.thomaspalma1.octsoc.customers.dto;

import org.hibernate.validator.constraints.br.CPF;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Customer data sent by the client")
public record CustomerRequest(

        @NotBlank
        @Size(max = 150)
        @Schema(example = "Maria Silva")
        String name,

        // The cpf column is char(11), so the formatted 000.000.000-00 that @CPF accepts is rejected
        @NotBlank
        @Pattern(regexp = "\\d{11}")
        @CPF
        @Schema(description = "Brazilian personal ID number (CPF), digits only",
                example = "52998224725")
        String cpf,

        @Size(max = 100)
        @Schema(example = "Rua das Flores")
        String street,

        @Size(max = 10)
        @Schema(description = "Street number as text, so values like 100A are accepted",
                example = "100A")
        String streetNumber,

        @Size(max = 100)
        @Schema(example = "Centro")
        String neighborhood,

        @Email
        @Size(max = 150)
        @Schema(example = "maria.silva@example.com")
        String email,

        @Size(max = 20)
        @Schema(description = "Phone number with area code",
                example = "11987654321")
        String phone) {

}
