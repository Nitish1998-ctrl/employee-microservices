package com.example.processor;

import com.example.models.EmiCalculationDTO;
import com.example.models.EmiSchedule;
import com.example.models.Loan;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class EmiProcessor
        implements ItemProcessor<Loan, EmiCalculationDTO> {

    @Override
    public EmiCalculationDTO process(Loan loan) throws Exception {

        double principal = loan.getLoanAmount();

        double annualInterest =
                loan.getInterestRate();

        int months =
                loan.getTenureMonths();

        double monthlyInterest =
                annualInterest / 12 / 100;

        // EMI Formula
        double emi =
                (principal * monthlyInterest *
                        Math.pow(
                                1 + monthlyInterest,
                                months
                        ))

                        /

                        (Math.pow(
                                1 + monthlyInterest,
                                months
                        ) - 1);

        List<EmiSchedule> schedules =
                new ArrayList<>();

        double balance = principal;

        for(int i=1; i<=months; i++) {

            double interest =
                    balance * monthlyInterest;

            double principalAmount =
                    emi - interest;

            balance =
                    balance - principalAmount;

            EmiSchedule schedule =
                    new EmiSchedule();

            schedule.setLoanId(
                    loan.getId()
            );

            schedule.setInstallmentNumber(i);

            schedule.setEmiAmount(
                    round(emi)
            );

            schedule.setInterestAmount(
                    round(interest)
            );

            schedule.setPrincipalAmount(
                    round(principalAmount)
            );

            schedule.setRemainingBalance(
                    round(Math.max(balance,0))
            );

            schedule.setDueDate(
                    LocalDate.now().plusMonths(i)
            );

            schedules.add(schedule);
        }

        return new EmiCalculationDTO(
                loan,
                schedules
        );
    }


    private double round(double value) {

        return Math.round(value * 100.0) / 100.0;
    }
}
