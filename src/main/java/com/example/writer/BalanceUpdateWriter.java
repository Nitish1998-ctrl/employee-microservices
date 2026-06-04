package com.example.writer;


import com.example.models.BankTransaction;
import com.example.repository.AccountRepository;
import com.example.repository.EmiRepository;
import com.example.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BalanceUpdateWriter implements ItemWriter<BankTransaction> {

    private final TransactionRepository transactionRepository;

    private final AccountRepository accountRepository;

    private final EmiRepository emiRepository;


    @Override
    public void write(Chunk<? extends BankTransaction> chunk) throws Exception {

        transactionRepository.saveAll(chunk.getItems());

        System.out.println(
                "Transactions saved: "
                        + chunk.getItems().size()
        );
    }
}
