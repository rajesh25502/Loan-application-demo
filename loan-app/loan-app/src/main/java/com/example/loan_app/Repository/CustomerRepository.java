package com.example.loan_app.Repository;


import com.example.loan_app.Entity.Customer;
import com.example.loan_app.Entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
