package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class InputParserTest {
    @DisplayName("단일 정수 파싱")
    @Test
    void parseSingleInt() {
        InputParser inputParser = new InputParser("3000");
        int a = inputParser.getSingleInt();
        assertThat(a).isEqualTo(3000);
    }

    @DisplayName("숫자로만 구성되지 않은 입력")
    @Test
    void stringConsistsOfChar() {
        InputParser inputParser = new InputParser("a");
        assertThatThrownBy(inputParser::getSingleInt)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 입력은 숫자로만 이루어져있어야합니다.");
    }

}
