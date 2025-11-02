package lotto.model;

import lotto.dto.ResultDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Result {
    private static final int AMOUNT_PER_LOTTO = 1000;
    private static final double PERCENTAGE_RATE = 100;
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
        return totalProfit() * PERCENTAGE_RATE / (lottoResults.size() * AMOUNT_PER_LOTTO);
    }

    public List<ResultDTO> getResults() {
        Map<Integer, Integer> rankCounts = resultsToMap();

        List<ResultDTO> results = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : rankCounts.entrySet()) {
            results.add(new ResultDTO(entry.getKey(), entry.getValue()));
        }
        return results;
    }

    private Map<Integer, Integer> resultsToMap() {
        Map<Integer, Integer> rankCounts = initializeMap();
        for (Rank r : lottoResults) {
            if (r == Rank.Other) {
                continue;
            }
            int prize = r.getPrize();
            rankCounts.put(prize, rankCounts.get(prize) + 1);
        }
        return rankCounts;
    }

    private Map<Integer, Integer> initializeMap() {
        Map<Integer, Integer> rankCounts = new HashMap<>();
        for (Rank r : Rank.values()) {
            if (r == Rank.Other) {
                continue;
            }
            rankCounts.put(r.getPrize(), 0);
        }
        return rankCounts;
    }

}
