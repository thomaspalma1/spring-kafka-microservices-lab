package io.github.thomaspalma1.octsoc.products.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Product returned by the API")
public record ProductResponse(

        @Schema(example = "1")
        Long id,

        @Schema(example = "Coffee 500 g")
        String name,

        @Schema(description = "Unit price in BRL",
                example = "19.90")
        BigDecimal unitPrice) {

}
