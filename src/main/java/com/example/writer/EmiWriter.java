package com.example.writer;

import com.example.models.EmiCalculationDTO;
import com.example.models.EmiSchedule;
import com.example.models.Loan;
import com.example.repository.EmiRepository;
import com.example.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class EmiWriter
        implements ItemWriter<EmiCalculationDTO> {

    private final EmiRepository emiRepository;

    private final LoanRepository loanRepository;


    @Override
    public void write(Chunk<? extends EmiCalculationDTO> chunk) throws Exception {
        List<EmiSchedule> allSchedules =
                new ArrayList<>();

        List<Loan> loans =
                new ArrayList<>();

        for(EmiCalculationDTO dto : chunk) {

            allSchedules.addAll(
                    dto.getEmiSchedules()
            );

            Loan loan = dto.getLoan();

            loan.setEmiProcessed(true);

            loans.add(loan);
        }

        emiRepository.saveAll(allSchedules);

        loanRepository.saveAll(loans);

        System.out.println(
                "EMI schedules generated"
        );
    }
}

