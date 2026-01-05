package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class LottosTest {

    @Nested
    @DisplayName("로또 리스트 생성 검증 테스트")
    class ValidationTest {

        @DisplayName("구입 금액 만큼 로또를 산다.")
        @Test
        public void buyLottoAsMushAsAmount() {
            //given
            int amount = 5_000;

            //When
            Lottos lottos = new Lottos(amount);

            //Then
            assertThat(lottos.getLottos())
                    .hasSize(5);
        }
    }
}
