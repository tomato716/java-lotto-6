package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class RankTest {

    @DisplayName("일치하는 당첨번호와 보너스 번호 당첨 유무에 따라 순위를 반환한다.")
    @ParameterizedTest
    @MethodSource("provideInvalidRank")
    public void correctReturnRank(int matchCount, boolean hasBonus, Rank rankResult) {
        //when
        Rank rank = Rank.calculate(matchCount, hasBonus);

        //then
        assertThat(rank).isEqualTo(rankResult);
    }


    static Stream<Arguments> provideInvalidRank() {
        return Stream.of(
                Arguments.of(0, false, Rank.MISS),
                Arguments.of(0, true, Rank.MISS),
                Arguments.of(1, false, Rank.MISS),
                Arguments.of(1, true, Rank.MISS),
                Arguments.of(2, false, Rank.MISS),
                Arguments.of(2, true, Rank.MISS),
                Arguments.of(3, false, Rank.RANK5),
                Arguments.of(3, true, Rank.RANK5),
                Arguments.of(4, false, Rank.RANK4),
                Arguments.of(4, true, Rank.RANK4),
                Arguments.of(5, false, Rank.RANK3),
                Arguments.of(5, true, Rank.RANK2),
                Arguments.of(6, false, Rank.RANK1),
                Arguments.of(6, true, Rank.RANK1)
        );
    }
}
