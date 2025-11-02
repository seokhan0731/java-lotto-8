package lotto.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

public class InputParserTest {
    @DisplayName("단일 정수 파싱")
    @Test
    void parseSingleInt() {
        int a = InputParser.getSingleInt("3000");
        assertThat(a).isEqualTo(3000);
    }

    @DisplayName("숫자로만 구성되지 않은 단일 입력")
    @Test
    void stringConsistsOfChar() {
        assertThatThrownBy(() -> {
            InputParser.getSingleInt("a");
        })
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 입력은 단일 숫자로만 이루어져있어야합니다.");
    }

    @DisplayName("쉼표로 구분된 정수들 파싱")
    @Test
    void parseMultiInt() {
        List<Integer> a = InputParser.getMultiInt("3,45");
        assertThat(a).isEqualTo(List.of(3, 45));
    }

}
