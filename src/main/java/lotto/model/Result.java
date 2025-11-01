package lotto.model;

import java.util.List;

public class Result {
    private static final int AMOUNT_PER_LOTTO = 1000;
    private static final int PERCENTAGE_RATE = 100;
    private List<Rank> lottoResults;

    public Result(List<Rank> lottoResults) {
        this.lottoResults = lottoResults;
    }

    public double profitRate() {
        double originRate = calculateRate();
        return Math.round(originRate * PERCENTAGE_RATE) / PERCENTAGE_RATE;
    }

    private long totalProfit() {
        return lottoResults.stream()
                .mapToLong(result -> result.getPrize())
                .sum();
    }

    private double calculateRate() {
        return totalProfit() / (lottoResults.size() * AMOUNT_PER_LOTTO) * PERCENTAGE_RATE;
    }
}
