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

}
