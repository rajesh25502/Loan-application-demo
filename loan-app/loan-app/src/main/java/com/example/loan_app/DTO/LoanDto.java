package com.example.loan_app.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;


import java.time.LocalDate;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanDto {
    private Long id;


    @NotNull
    @Min(0)
    private Double amount;


    @NotNull
    private Integer termMonths;


    private Double interestRate;
    private LocalDate startDate;
    private String status;
    private Long customerId;
}

