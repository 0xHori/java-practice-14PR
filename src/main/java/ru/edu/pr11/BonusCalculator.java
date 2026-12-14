package ru.edu.pr11;

public class BonusCalculator {
    private static final double KPI_THRESHOLD = 88.0;
    private final double kpiThreshold;

    public BonusCalculator() {
        this(KPI_THRESHOLD);
    }

    public BonusCalculator(double kpiThreshold) {
        if (!Double.isFinite(kpiThreshold) || kpiThreshold < 0) {
            throw new IllegalArgumentException("Граница KPI должна быть конечной и неотрицательной");
        }
        this.kpiThreshold = kpiThreshold;
    }

    public double calculate(EmployeePerformance p) {
        validate(p);
        double rate = p.kpiPercent() >= kpiThreshold ? 0.15 : 0.05;
        if (p.rating() == 5) {
            rate += 0.05;
        }
        if (p.years() > 5) {
            rate += 0.02;
        }
        return p.salary() * rate;
    }

    private void validate(EmployeePerformance p) {
        if (p == null) {
            throw new IllegalArgumentException("Данные сотрудника обязательны");
        }
        if (!Double.isFinite(p.salary()) || !Double.isFinite(p.kpiPercent())
                || p.salary() < 0 || p.kpiPercent() < 0 || p.rating() < 0 || p.years() < 0) {
            throw new IllegalArgumentException("Показатели должны быть конечными и неотрицательными");
        }
    }
}
