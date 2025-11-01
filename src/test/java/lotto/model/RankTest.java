package lotto.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RankTest {
    @DisplayName("단일 로또 등수 계산")
    @Test
    void rankOneLotto() {
        Lottos myLottos = new Lottos(1);
        NumberGenerator a = new FakeGenerator(List.of(1, 2, 3, 4, 5, 6));
        myLottos.issueLottos(a);
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Rank> result = Rank.valueOf(myLottos.matchNumbersAll(winningLotto));
        assertThat(result).hasSize(1);
        assertThat(result).containsExactly(Rank.First);
    }
}