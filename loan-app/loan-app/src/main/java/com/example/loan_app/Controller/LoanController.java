package com.example.loan_app.Controller;

import com.example.loan_app.DTO.CreateLoanRequest;
import com.example.loan_app.DTO.LoanDto;
import com.example.loan_app.Exception.LoanControllerException;
import com.example.loan_app.Service.LoanService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/loans")
public class LoanController {

    private final LoanService loanService;


    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }
    @PostMapping
    public ResponseEntity<LoanDto> createLoan(@Valid @RequestBody CreateLoanRequest req) {
        LoanDto dto = loanService.createLoan(req);
        return ResponseEntity.created(URI.create("/api/v1/loans/" + dto.getId())).body(dto);
    }


    @GetMapping("/{id}")
    public ResponseEntity<LoanDto> getLoan(@PathVariable Long id) {
        return ResponseEntity.ok(loanService.getLoan(id));
    }


}
