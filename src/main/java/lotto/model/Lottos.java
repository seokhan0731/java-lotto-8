package lotto.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Lottos {
    private List<Lotto> lottos;
    private final int quantity;

    public Lottos(int quantity) {
        this.lottos = new ArrayList<>(quantity);
        this.quantity = quantity;
    }

    public void issueLottos(NumberGenerator generator) {
        while (lottos.size() < quantity) {
            List<Integer> numbers = generator.generateNumbers();
            Lotto newLotto = new Lotto(numbers);

            lottos.add(newLotto);
        }
    }

    public List<Lotto> getLottos() {
        return lottos;
    }

    public List<Integer> matchNumbers(Lotto winningLotto) {
        return lottos.stream()
                .map(lotto -> lotto.matchNumbers(winningLotto))
                .collect(Collectors.toList());
    }

    public List<Boolean> matchWithBonusNumber(Bonus number) {
        return lottos.stream()
                .map(lotto -> lotto.matchBonus(number))
                .collect(Collectors.toList());
    }
}
