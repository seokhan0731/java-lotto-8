package lotto.controller;

import lotto.model.*;
import lotto.util.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        Amount validAmount = getValidAmount();
        Lottos myLottos = new Lottos(validAmount.buy());
        issueLottos(myLottos);
        printMyLottos(validAmount.buy(), myLottos);

        Lotto winningLotto = getValidWinningLotto();
        Bonus validBonus = getValidBonus(winningLotto);

        Result lottoResult = new Result(Rank.valueOf(myLottos.matchNumbersAll(winningLotto), myLottos.matchBonusAll(validBonus)));
        printResults(lottoResult);
    }

    private Amount getValidAmount() {
        while (true) {
            try {
                String amountInput = inputView.readAmount();
                int validAmount = InputParser.getSingleInt(amountInput);
                return new Amount(validAmount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Lotto getValidWinningLotto() {
        while (true) {
            try {
                String lottoInput = inputView.readLotto();
                List<Integer> validLotto = InputParser.getMultiInt(lottoInput);
                return new Lotto(validLotto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Bonus getValidBonus(Lotto winningLotto) {
        while (true) {
            try {
                String bonusInput = inputView.readBonus();
                int validBonus = InputParser.getSingleInt(bonusInput);
                return new Bonus(validBonus, winningLotto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void issueLottos(Lottos lottos) {
        NumberGenerator randomGenerator = new RandomGenerator();
        lottos.issueLottos(randomGenerator);
    }

    private void printMyLottos(int amount, Lottos lottos) {
        outputView.printLottosHeader(amount);
        outputView.printLottos(lottos.getNumbersAll());
    }

    private void printResults(Result lottoResult) {
        outputView.printResultHeader();
        outputView.printLottosResults(Rank.getCategory(), lottoResult.getResults());
        outputView.printProfitRate(lottoResult.profitRate());
    }

}
