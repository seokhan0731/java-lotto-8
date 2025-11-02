package lotto.view;

import lotto.dto.CategoryDTO;
import lotto.dto.ResultDTO;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
    private final String LOTTOS_HEADER = "%d를 구매했습니다.\012";
    private final String RESULT_HEADER = "당첨 통계\012---";
    private final String RESULT_PROMPT_EXCEPT_2ND = "%d개 일치 (%,d) - %d개\012";
    private final String RESULT_PROMPT_2ND = "%d개 일치, 보너스 볼 일치 (%,d) - %d개\012";
    private final String TOTAL_PROFIT_PROMPT = "총 수익률은 %f%%입니다.";
    private final int secondPrize = 30000000;

    public void printLottosHeader(int amount) {
        System.out.printf(LOTTOS_HEADER, amount);
    }

    public void printLottos(List<List<Integer>> lottos) {
        lottos.forEach(this::printSingleLotto);
    }

    private void printSingleLotto(List<Integer> lotto) {
        System.out.println(lotto.stream()
                .sorted()
                .collect(Collectors.toList()));
    }

    public void printResultHeader() {
        System.out.println(RESULT_HEADER);
    }

    public void printResults(List<CategoryDTO> categories, List<ResultDTO> results, int totalProfit) {
        List<CategoryDTO> sortedCategories = categories.stream()
                .sorted(Comparator.comparing(CategoryDTO::prize).reversed())
                .toList();

        List<ResultDTO> sortedResults = results.stream()
                .sorted(Comparator.comparing(ResultDTO::prize).reversed())
                .toList();

        for (int i = 0; i < sortedCategories.size(); i++) {
            printSingleResult(sortedCategories.get(i), sortedResults.get(i));
        }
        System.out.printf(TOTAL_PROFIT_PROMPT, totalProfit);
    }

    private void printSingleResult(CategoryDTO category, ResultDTO result) {
        if (result.prize() == secondPrize) {
            System.out.printf(RESULT_PROMPT_2ND, category.matchCount(), category.prize(), result.number());
            return;
        }
        System.out.printf(RESULT_PROMPT_EXCEPT_2ND, category.matchCount(), category.prize(), result.number());
    }
}
