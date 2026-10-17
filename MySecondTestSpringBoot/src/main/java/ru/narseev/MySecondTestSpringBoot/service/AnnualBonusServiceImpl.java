package ru.narseev.MySecondTestSpringBoot.service;

import org.springframework.stereotype.Service;
import ru.narseev.MySecondTestSpringBoot.model.Positions;

import java.time.LocalDate;

@Service
public class AnnualBonusServiceImpl implements AnnualBonusService {

    @Override
    public double calculate(Positions positions, double salary, double bonus, int workDays) {
        int daysInYear = LocalDate.now().lengthOfYear();
        return salary * bonus * daysInYear * positions.getPositionCoefficient() / workDays;
    }

    @Override
    public double calculateQuarterlyBonus(Positions positions, double salary, double bonus, int workDays) {
        if (!positions.isManager()) {
            throw new IllegalArgumentException("Квартальная премия рассчитывается только для управленцев");
        }
        return calculate(positions, salary, bonus, workDays) / 4;
    }

}
