package io.github.thomaspalma1.octsoc.products.controller;

import java.net.URI;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import io.github.thomaspalma1.octsoc.products.model.Product;
import io.github.thomaspalma1.octsoc.products.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
@Tag(name = "Products",
     description = "Product registration for the web and mobile channels")
public class ProductController {

    private final ProductService service;

    @PostMapping
    @Operation(summary = "Register a product",
               description = "Saves a new product and returns it with the generated id.")
    @ApiResponse(responseCode = "201",
                 description = "Product registered",
                 headers = @Header(name = HttpHeaders.LOCATION,
                                   description = "URI of the registered product"))
    @ApiResponse(responseCode = "400",
                 description = "Malformed request body",
                 content = @Content)
    public ResponseEntity<Product> save(@RequestBody Product product) {
        service.save(product);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(product.getId())
                .toUri();
        return ResponseEntity.created(location).body(product);
    }
    
    @GetMapping("{id}")
    @Operation(summary = "Find a product by id")
    @ApiResponse(responseCode = "200",
                 description = "Product found")
    @ApiResponse(responseCode = "404",
                 description = "Product not found",
                 content = @Content)
    public ResponseEntity<Product> findProduct (@Parameter(description = "Product id") @PathVariable("id")Long id){
        return service
            .findProduct(id)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
