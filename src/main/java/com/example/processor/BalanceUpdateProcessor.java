package com.example.processor;

import com.example.models.Account;
import com.example.models.BankTransaction;
import com.example.models.EmiSchedule;
import com.example.models.Loan;
import com.example.repository.AccountRepository;
import com.example.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor

public class BalanceUpdateProcessor implements ItemProcessor<EmiSchedule, BankTransaction>
{
    private final LoanRepository loanRepository;

    private final AccountRepository accountRepository;


    @Override
    public BankTransaction process(EmiSchedule emi)
    {
        Loan loan =
                loanRepository.findById(
                        emi.getLoanId()
                ).orElseThrow();

        Account account =
                accountRepository.findByEmployeeId(
                        loan.getEmployeeId()
                ).orElseThrow();

        // Deduct EMI
        double updatedBalance =
                account.getBalance()
                        - emi.getEmiAmount();

        if(updatedBalance < 0) {

            throw new RuntimeException(
                    "Insufficient Balance"
            );
        }

        account.setBalance(updatedBalance);

        BankTransaction transaction =
                new BankTransaction();

        transaction.setAccountId(
                account.getId()
        );

        transaction.setTransactionType(
                "EMI_DEBIT"
        );

        transaction.setAmount(
                emi.getEmiAmount()
        );

        transaction.setBalanceAfterTransaction(
                updatedBalance
        );

        transaction.setTransactionDate(
                LocalDateTime.now()
        );

        transaction.setRemarks(
                "EMI Deducted"
        );

        return transaction;
    }
}

