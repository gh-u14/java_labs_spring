package ru.narseev.MySecondTestSpringBoot.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AbstractDependsOnBeanFactoryPostProcessor;
import ru.narseev.MySecondTestSpringBoot.model.Positions;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.time.Year;

class AnnualBonusServiceImplTest {

    @Test
    void calculate() {

        //given
        Positions positions = Positions.HR;
        double bonus = 2.0;
        int workDays = 243;
        double salary = 100000.0;

        //when
        double result = new AnnualBonusServiceImpl().calculate(positions, salary, bonus, workDays);

        //then
        int daysInYear = Year.now().isLeap() ? 366 : 365;
        double expected = salary * bonus * daysInYear * positions.getPositionCoefficient() / workDays;
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void calculateQuarterlyBonusForManager() {
        Positions positions = Positions.TL;
        double bonus = 2.0;
        int workDays = 243;
        double salary = 100000.0;

        AnnualBonusServiceImpl service = new AnnualBonusServiceImpl();
        double result = service.calculateQuarterlyBonus(positions, salary, bonus, workDays);

        double expected = service.calculate(positions, salary, bonus, workDays) / 4;
        assertThat(result).isEqualTo(expected);
    }

    @Test
    void calculateQuarterlyBonusForNonManager() {
        AnnualBonusServiceImpl service = new AnnualBonusServiceImpl();

        assertThrows(IllegalArgumentException.class,
                () -> service.calculateQuarterlyBonus(Positions.HR, 100000.0, 2.0, 243));
    }
}