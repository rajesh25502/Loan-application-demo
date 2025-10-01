package com.example.loan_app.Service;

import com.example.loan_app.DTO.CreateLoanRequest;
import com.example.loan_app.DTO.LoanDto;
import com.example.loan_app.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface LoanService {
    LoanDto createLoan(CreateLoanRequest req);
    LoanDto getLoan(Long id);
}
