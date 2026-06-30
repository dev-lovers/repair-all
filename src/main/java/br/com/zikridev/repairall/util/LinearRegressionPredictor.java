package br.com.zikridev.repairall.util;

import java.util.List;

public class LinearRegressionPredictor {

    public static class DataPoint {
        // Índice do mês
        private final double x;

        // Quantidade vendida/saída
        private final double y;

        public DataPoint(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    public static double forecastNextPeriod(List<DataPoint> history) {
        if (history == null || history.isEmpty()) {
            return 0.0;
        }
        if (history.size() == 1) {
            // Sem pontos suficientes para traçar tendência
            return history.get(0).y;
        }

        int n = history.size();
        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0;

        for (DataPoint point : history) {
            sumX += point.x;
            sumY += point.y;
            sumXY += point.x * point.y;
            sumX2 += point.x * point.x;
        }

        // Cálculo da inclinação (a) e da interceptação (b) da reta
        double denominator = (n * sumX2) - (sumX * sumX);
        if (denominator == 0)
            // Evita divisão por zero caso o X seja estático
            return sumY / n;

        double a = ((n * sumXY) - (sumX * sumY)) / denominator;
        double b = (sumY - (a * sumX)) / n;

        // Previsão para o próximo período (n + 1)
        double nextX = n + 1;
        double forecast = (a * nextX) + b;

        return Math.max(0.0, forecast);
    }

}