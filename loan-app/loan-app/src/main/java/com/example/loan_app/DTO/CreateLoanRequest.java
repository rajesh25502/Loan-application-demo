package com.example.loan_app.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateLoanRequest {
    @NotNull
    @Min(1)
    private Double amount;


    @NotNull
    private Integer termMonths;


    @NotNull
    private Long customerId;
}
