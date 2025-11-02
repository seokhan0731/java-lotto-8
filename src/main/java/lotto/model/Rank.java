package lotto.model;

import lotto.dto.CategoryDTO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public enum Rank {
    First(6, 2000000000),
    Second(5, 30000000),
    Third(5, 1500000),
    Fourth(4, 50000),
    Fifth(3, 5000),
    Other(0, 0);

    private final int matchCount;
    private final int prize;

    Rank(int matchCount, int prize) {
        this.matchCount = matchCount;
        this.prize = prize;
    }

    public static List<Rank> valueOf(List<Integer> matchCounts, List<Boolean> matchBonuses) {
        List<Rank> result = new ArrayList<>();
        for (int i = 0; i < matchCounts.size(); i++) {
            result.add(valueOfOneCondition(matchCounts.get(i), matchBonuses.get(i)));
        }
        return result;
    }

    private static Rank valueOfOneCondition(Integer matchCount, Boolean matchBonus) {
        if (matchCount == 6) {
            return First;
        }
        if (matchCount == 5) {
            return decideByBonus(matchBonus);
        }
        if (matchCount == 4) {
            return Fourth;
        }
        if (matchCount == 3) {
            return Fifth;
        }
        return Other;
    }

    private static Rank decideByBonus(Boolean matchBonus) {
        if (matchBonus) {
            return Second;
        }
        return Third;
    }

    public static List<CategoryDTO> getCategory() {
        List<Rank> rank = Arrays.asList(Rank.values());
        List<CategoryDTO> category = new ArrayList<>();
        for (Rank r : rank) {
            if (r == Other) {
                continue;
            }
            category.add(new CategoryDTO(r.matchCount, r.prize));
        }
        return category.reversed();
    }

    public int getPrize() {
        return prize;
    }
}
