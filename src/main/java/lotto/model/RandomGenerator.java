package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class RandomGenerator implements NumberGenerator {
    public List<Integer> generateNumbers() {
        return Randoms.pickUniqueNumbersInRange(1,45, 6);
    }
}
