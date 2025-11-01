package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

public class LottosTest {
    @DisplayName("발행할 로또 수에 맞춘 로또들 생성")
    @Test
    void generateLottos() {
        Amount amount = new Amount(2000);
        Lottos lottos = new Lottos(amount.buy());
        NumberGenerator a = new FakeGenerator(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12));
        lottos.issueLottos(a);
        assertThat(lottos.getLottos().size()).isEqualTo(2);
    }
}
