package ru.edu.pr11;

public final class SelfCheck {
    private static int passed;
    private static int failed;

    private SelfCheck() {
    }

    public static void main(String[] args) {
        BonusCalculator calculator = new BonusCalculator();
        checkBonus("KPI 79.99", calculator, 79.99, 4, 2, 5000);
        checkBonus("KPI 80.00 при варианте 1", calculator, 80, 4, 2, 5000);
        checkBonus("KPI 87.99", calculator, 87.99, 4, 2, 5000);
        checkBonus("KPI 88.00", calculator, 88, 4, 2, 15000);
        checkBonus("KPI 88.01", calculator, 88.01, 4, 2, 15000);
        checkBonus("Рейтинг 5", calculator, 88, 5, 2, 20000);
        checkBonus("Стаж ровно 5 лет", calculator, 88, 4, 5, 15000);
        checkBonus("Стаж 6 лет", calculator, 88, 4, 6, 17000);
        checkBonus("Сумма доплат", calculator, 100, 5, 6, 22000);
        checkInvalid("Отрицательный оклад",
                () -> calculator.calculate(new EmployeePerformance(-1, 88, 4, 2)));
        checkInvalid("Отрицательный KPI",
                () -> calculator.calculate(new EmployeePerformance(100000, -1, 4, 2)));
        checkInvalid("Отрицательный рейтинг",
                () -> calculator.calculate(new EmployeePerformance(100000, 88, -1, 2)));
        checkInvalid("Отрицательный стаж",
                () -> calculator.calculate(new EmployeePerformance(100000, 88, 4, -1)));
        checkInvalid("Нет данных сотрудника", () -> calculator.calculate(null));
        checkInvalid("KPI NaN",
                () -> calculator.calculate(new EmployeePerformance(100000, Double.NaN, 4, 2)));

        System.out.printf("Итого: PASS = %d, FAIL = %d%n", passed, failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void checkBonus(String name, BonusCalculator calculator, double kpi,
                                   int rating, int years, double expected) {
        try {
            double actual = calculator.calculate(new EmployeePerformance(100000, kpi, rating, years));
            report(name, Math.abs(actual - expected) < 0.000001);
        } catch (RuntimeException error) {
            report(name, false);
        }
    }

    private static void checkInvalid(String name, Runnable action) {
        try {
            action.run();
            report(name, false);
        } catch (IllegalArgumentException expected) {
            report(name, true);
        } catch (RuntimeException error) {
            report(name, false);
        }
    }

    private static void report(String name, boolean ok) {
        if (ok) {
            passed++;
        } else {
            failed++;
        }
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
    }
}
