package lotto.model;

public class Amount {
    private static final int AMOUNT_PER_LOTTO = 1000;
    int amount;

    public Amount(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 양수여야합니다.");
        }
        if (amount % AMOUNT_PER_LOTTO != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원으로 나누어 떨어져야합니다.");
        }
    }

    public int buy() {
        return amount / AMOUNT_PER_LOTTO;
    }

}
