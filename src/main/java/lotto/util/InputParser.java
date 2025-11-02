package lotto.util;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class InputParser {
    private static final Pattern INVALID_PATTERN = Pattern.compile("[^,0-9]");

    public static int getSingleInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 입력은 단일 숫자로만 이루어져있어야합니다.");
        }
    }

    public static List<Integer> getMultiInt(String input) {
        if (!validateFormat(input)) {
            throw new IllegalArgumentException("[ERROR] 입력은 숫자와 쉼표 구성만 허용합니다.");
        }
        if (!validateDelimiterUse(input)) {
            throw new IllegalArgumentException("[ERROR] 쉼표는 숫자 사이에 하나씩만 존재할 수 있습니다.");
        }
        return Arrays.asList(input.split(","))
                .stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    private static boolean validateFormat(String input) {
        if (INVALID_PATTERN.matcher(input).find()) {
            return false;
        }
        return true;
    }

    private static boolean validateDelimiterUse(String input) {
        if (input.contains(",,") || input.startsWith(",") || input.endsWith(",")) {
            return false;
        }
        return true;
    }
}
