package lotto.model;

import java.util.List;
import java.util.stream.Collectors;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        if (numbers
                .stream()
                .distinct()
                .count() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복되면 안됩니다.");
        }
        if (!(numbers
                .stream()
                .allMatch(number -> number >= 1 && number <= 45))) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1~45 사이의 숫자만 가집니다.");
        }
    }

    public int matchNumbers(Lotto winningLotto) {
        long count = numbers.stream()
                .filter(winningLotto.numbers::contains)
                .count();
        return (int) count;
    }

    public boolean duplicateWithBonus(int bonusNUmber) {
        if (numbers.contains(bonusNUmber)) {
            return true;
        }
        return false;
    }

    public boolean matchBonus(Bonus bonusNumber) {
        return bonusNumber.matchBonusNumber(this.numbers);
    }

    public List<Integer> getSortedNumbers() {
        return numbers.stream()
                .sorted()
                .collect(Collectors.toList());
    }
}
