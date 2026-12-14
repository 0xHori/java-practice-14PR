package ru.edu.pr11;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BonusCalculatorTest {
    private static final double EPSILON = 0.000001;

    @Test
    void negativeSalaryMustBeRejected() {
        EmployeePerformance performance = new EmployeePerformance(-1, 88, 4, 2);
        assertThrows(IllegalArgumentException.class,
                () -> new BonusCalculator().calculate(performance));
    }

    @Test
    void boundaryAtEightyPercent() {
        BonusCalculator calculator = new BonusCalculator(80);
        double below = calculator.calculate(new EmployeePerformance(100000, 79.99, 4, 2));
        double atBoundary = calculator.calculate(new EmployeePerformance(100000, 80, 4, 2));
        assertEquals(5000, below, EPSILON);
        assertEquals(15000, atBoundary, EPSILON);
    }

    @ParameterizedTest
    @CsvSource({
            "0, 5000",
            "79.99, 5000",
            "80, 5000",
            "87.99, 5000",
            "88, 15000",
            "88.01, 15000",
            "100, 15000"
    })
    void variantKpiBoundary(double kpi, double expectedBonus) {
        BonusCalculator calculator = new BonusCalculator();
        EmployeePerformance performance = new EmployeePerformance(100000, kpi, 4, 2);
        double actualBonus = calculator.calculate(performance);
        assertEquals(expectedBonus, actualBonus, EPSILON);
    }

    @Test
    void ratingFiveAddsFivePercentagePoints() {
        double bonus = new BonusCalculator().calculate(
                new EmployeePerformance(100000, 88, 5, 2));
        assertEquals(20000, bonus, EPSILON);
    }

    @Test
    void ratingFourHasNoExtraRate() {
        double bonus = new BonusCalculator().calculate(
                new EmployeePerformance(100000, 88, 4, 2));
        assertEquals(15000, bonus, EPSILON);
    }

    @Test
    void fiveYearsHasNoExtraRate() {
        double bonus = new BonusCalculator().calculate(
                new EmployeePerformance(100000, 88, 4, 5));
        assertEquals(15000, bonus, EPSILON);
    }

    @Test
    void sixYearsAddsTwoPercentagePoints() {
        double bonus = new BonusCalculator().calculate(
                new EmployeePerformance(100000, 88, 4, 6));
        assertEquals(17000, bonus, EPSILON);
    }

    @Test
    void supplementsAreAddedTogether() {
        double bonus = new BonusCalculator().calculate(
                new EmployeePerformance(100000, 100, 5, 6));
        assertEquals(22000, bonus, EPSILON);
    }

    @Test
    void zeroSalaryIsAllowed() {
        assertEquals(0, new BonusCalculator().calculate(
                new EmployeePerformance(0, 88, 5, 6)), EPSILON);
    }

    @Test
    void negativeKpiMustBeRejected() {
        assertThrows(IllegalArgumentException.class, () -> new BonusCalculator().calculate(
                new EmployeePerformance(100000, -1, 4, 2)));
    }

    @Test
    void negativeRatingMustBeRejected() {
        assertThrows(IllegalArgumentException.class, () -> new BonusCalculator().calculate(
                new EmployeePerformance(100000, 88, -1, 2)));
    }

    @Test
    void negativeYearsMustBeRejected() {
        assertThrows(IllegalArgumentException.class, () -> new BonusCalculator().calculate(
                new EmployeePerformance(100000, 88, 4, -1)));
    }

    @Test
    void nullPerformanceMustBeRejected() {
        assertThrows(IllegalArgumentException.class, () -> new BonusCalculator().calculate(null));
    }

    @ParameterizedTest
    @CsvSource({"NaN, 88", "Infinity, 88", "100000, NaN", "100000, Infinity"})
    void nonFiniteNumbersMustBeRejected(double salary, double kpi) {
        assertThrows(IllegalArgumentException.class, () -> new BonusCalculator().calculate(
                new EmployeePerformance(salary, kpi, 4, 2)));
    }

    @Test
    void repeatedCalculationHasNoSharedState() {
        BonusCalculator calculator = new BonusCalculator();
        EmployeePerformance first = new EmployeePerformance(100000, 88, 5, 6);
        EmployeePerformance second = new EmployeePerformance(100000, 0, 4, 0);
        assertEquals(22000, calculator.calculate(first), EPSILON);
        assertEquals(5000, calculator.calculate(second), EPSILON);
        assertEquals(22000, calculator.calculate(first), EPSILON);
    }

    @Test
    void invalidThresholdMustBeRejected() {
        assertThrows(IllegalArgumentException.class, () -> new BonusCalculator(-1));
        assertThrows(IllegalArgumentException.class, () -> new BonusCalculator(Double.NaN));
    }
}
