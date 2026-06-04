package com.example.processor;

import com.example.models.Account;
import com.example.models.AccountStatement;
import com.example.models.BankTransaction;
import com.example.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.YearMonth;

@Component
@RequiredArgsConstructor
public class StatementProcessor implements ItemProcessor<BankTransaction, AccountStatement>
{
    private final AccountRepository accountRepository;

    @Override
    public AccountStatement process(BankTransaction tx) throws Exception {

        Account account =
                accountRepository.findById(
                        tx.getAccountId()
                ).orElseThrow();

        AccountStatement statement =
                new AccountStatement();

        statement.setAccountId(
                account.getId()
        );

        statement.setStatementMonth(
                YearMonth.now().toString()
        );

        statement.setTotalDebit(
                tx.getAmount()
        );

        statement.setClosingBalance(
                tx.getBalanceAfterTransaction()
        );

        statement.setGeneratedDate(
                LocalDateTime.now()
        );

        return statement;
    }
}
