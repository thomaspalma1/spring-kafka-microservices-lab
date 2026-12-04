package io.github.thomaspalma1.octsoc.customers.controller;

import java.net.URI;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import io.github.thomaspalma1.octsoc.customers.model.Customer;
import io.github.thomaspalma1.octsoc.customers.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/customers")
@Tag(name = "Customers",
     description = "Customer registration for the web and mobile channels")
public class CustomerController {

    private final CustomerService service;

    @PostMapping
    @Operation(summary = "Register a customer",
               description = "Saves a new customer and returns it with the generated id.")
    @ApiResponse(responseCode = "201",
                 description = "Customer registered",
                 headers = @Header(name = HttpHeaders.LOCATION,
                                   description = "URI of the registered customer"))
    @ApiResponse(responseCode = "400",
                 description = "Malformed request body",
                 content = @Content)
    public ResponseEntity<Customer> save(@RequestBody Customer customer) {
        service.save(customer);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(customer.getId())
                .toUri();
        return ResponseEntity.created(location).body(customer);
    }

    @GetMapping("{id}")
    @Operation(summary = "Find a customer by id")
    @ApiResponse(responseCode = "200",
                 description = "Customer found")
    @ApiResponse(responseCode = "404",
                 description = "Customer not found",
                 content = @Content)
    public ResponseEntity<Customer> findCustomer(@Parameter(description = "Customer id") @PathVariable("id") Long id) {
        return service
                .findCustomer(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
    
