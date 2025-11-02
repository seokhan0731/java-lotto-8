package lotto.util;

public class InputParser {
    private String input;

    public InputParser(String input) {
        this.input = input;
    }

    public int getSingleInt() {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 입력은 숫자로만 이루어져있어야합니다.");
        }
    }

}
