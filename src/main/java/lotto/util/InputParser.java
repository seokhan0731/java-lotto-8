package lotto.util;

public class InputParser {
    public static int getSingleInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 입력은 단일 숫자로만 이루어져있어야합니다.");
        }
    }
}
