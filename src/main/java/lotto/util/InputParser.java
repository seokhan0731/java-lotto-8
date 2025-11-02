package lotto.util;

public class InputParser {
    private String input;

    public InputParser(String input) {
        this.input = input;
    }

    public int getSingleInt() {
        return Integer.parseInt(input);
    }


}
