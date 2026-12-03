package io.github.thomaspalma1.octsoc.customers.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Customer returned by the API")
public record CustomerResponse(

        @Schema(example = "1")
        Long id,

        @Schema(example = "Maria Silva")
        String name,

        @Schema(description = "Brazilian personal ID number (CPF), digits only",
                example = "52998224725")
        String cpf,

        @Schema(example = "Rua das Flores")
        String street,

        @Schema(description = "Street number as text, so values like 100A are accepted",
                example = "100A")
        String streetNumber,

        @Schema(example = "Centro")
        String neighborhood,

        @Schema(example = "maria.silva@example.com")
        String email,

        @Schema(description = "Phone number with area code",
                example = "11987654321")
        String phone) {

}
