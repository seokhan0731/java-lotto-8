package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ResultTest {
    @DisplayName("수익률 계산")
    @Test
    void calculateProfit() {
        Lottos myLottos = new Lottos(1);
        NumberGenerator a = new FakeGenerator(List.of(1, 2, 3, 4, 5, 6));
        myLottos.issueLottos(a);
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Bonus bonusNumber = new Bonus(30, winningLotto);
        List<Rank> rankResult = Rank.valueOf(myLottos.matchNumbersAll(winningLotto), myLottos.matchBonusAll(bonusNumber));

        Result priceResult = new Result(rankResult);
        assertThat(priceResult.profitRate()).isEqualTo(200000000);
    }
}
