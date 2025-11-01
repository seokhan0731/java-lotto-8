package lotto.model;

import java.util.List;

public class Bonus {
    private final int number;

    public Bonus(int number, Lotto winningLotto) {
        validate(number, winningLotto);
        this.number = number;
    }

    private void validate(int number, Lotto winningLotto) {
        if (!(number >= 1 && number <= 45)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 사이의 숫자만 가집니다.");
        }
        if (winningLotto.duplicateWithBonus(number)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 로또 번호와 중복되면 안됩니다.");
        }
    }

    public boolean matchBonusNumber(List<Integer> lottoNumbers) {
        if (lottoNumbers.contains(number)) {
            return true;
        }
        return false;
    }
}
