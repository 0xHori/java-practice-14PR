package ru.edu.pr11;

import java.util.Locale;

public final class App {
    private static final double SALARY = 100000;
    private static final double KPI_PERCENT = 88;
    private static final int RATING = 4;
    private static final int YEARS = 2;

    private App() {
    }

    public static void main(String[] args) {
        if (args.length != 0 && args.length != 4) {
            System.err.println("Формат: App <salary> <kpiPercent> <rating> <years>");
            System.exit(1);
            return;
        }
        try {
            EmployeePerformance performance = new EmployeePerformance(SALARY, KPI_PERCENT, RATING, YEARS);
            if (args.length == 4) {
                performance = new EmployeePerformance(Double.parseDouble(args[0]),
                        Double.parseDouble(args[1]), Integer.parseInt(args[2]),
                        Integer.parseInt(args[3]));
            }
            double bonus = new BonusCalculator().calculate(performance);
            System.out.printf(Locale.ROOT, "Оклад %.2f, KPI %.2f%%, рейтинг %d, стаж %d%n",
                    performance.salary(), performance.kpiPercent(), performance.rating(), performance.years());
            System.out.printf(Locale.ROOT, "Премия %.2f%n", bonus);
        } catch (IllegalArgumentException error) {
            System.err.println("Ошибка входных данных. " + error.getMessage());
            System.exit(1);
        }
    }
}
