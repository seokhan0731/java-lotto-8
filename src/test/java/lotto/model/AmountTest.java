package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class AmountTest {
    @DisplayName("구입 금액 1,000원으로 나누어 떨어지지 않는 경우 예외처리")
    @Test
    void amountDivideException() {
        assertThatThrownBy(() -> new Amount(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 구입 금액은 1,000원으로 나누어 떨어져야합니다.");
    }
}
