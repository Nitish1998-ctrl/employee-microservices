package com.example.writer;

import com.example.models.AccountStatement;
import com.example.repository.StatementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StatementWriter implements ItemWriter<AccountStatement> {

    private final StatementRepository repository;

    @Override
    public void write(Chunk<? extends AccountStatement> chunk) throws Exception {

        repository.saveAll(chunk.getItems());

        System.out.println(
                "Statements generated"
        );
    }
}
