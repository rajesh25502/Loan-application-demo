package com.example.loan_app.Service;

import com.example.loan_app.DTO.CreateLoanRequest;
import com.example.loan_app.DTO.LoanDto;
import com.example.loan_app.Entity.Customer;
import com.example.loan_app.Entity.Loan;
import com.example.loan_app.Entity.LoanStatus;
import com.example.loan_app.Repository.CustomerRepository;
import com.example.loan_app.Repository.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional
public class LoanServiceImpl implements LoanService{
    private final LoanRepository loanRepository;
    private final CustomerRepository customerRepository;


    public LoanServiceImpl(LoanRepository loanRepository, CustomerRepository customerRepository) {
        this.loanRepository = loanRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public LoanDto createLoan(CreateLoanRequest req) {
        Customer customer = customerRepository.findById(req.getCustomerId())
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));


        Loan loan = Loan.builder()
                .amount(req.getAmount())
                .termMonths(req.getTermMonths())
                .interestRate(10.0)
                .startDate(LocalDate.now())
                .status(LoanStatus.PENDING)
                .customer(customer)
                .build();
        Loan saved = loanRepository.save(loan);
        return toDto(saved);
    }

    @Override
    public LoanDto getLoan(Long id) {
        return loanRepository.findById(id).map(this::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Loan not found"));
    }

    private LoanDto toDto(Loan loan) {
        return LoanDto.builder()
                .id(loan.getId())
                .amount(loan.getAmount())
                .termMonths(loan.getTermMonths())
                .interestRate(loan.getInterestRate())
                .startDate(loan.getStartDate())
                .status(loan.getStatus() == null ? null : loan.getStatus().name())
                .customerId(loan.getCustomer() == null ? null : loan.getCustomer().getId())
                .build();
    }
}
