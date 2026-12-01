package io.github.thomaspalma1.octsoc.products.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Schema(description = "Product data sent by the client")
public record ProductRequest(

        @NotBlank
        @Size(max = 100)
        @Schema(example = "Coffee 500 g")
        String name,

        @NotNull
        @Positive
        @Digits(integer = 14,
                fraction = 2)
        @Schema(description = "Unit price in BRL, with up to 2 decimal places",
                example = "19.90")
        BigDecimal unitPrice) {

}
