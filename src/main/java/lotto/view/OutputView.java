package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.Rank;

public class OutputView {


    public void printBuyTicket(int ticket) {
        System.out.printf("\n%d개를 구매했습니다.\n", ticket);
    }

    public void printBoughtLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printRankResult(Map<Rank, Integer> rankResult) {
        System.out.println("\n당첨 통계\n---");
        for (Rank rank : Rank.values()) {
            if (rank == Rank.MISS) {
                continue;
            }
            System.out.printf("%d개 %s - %d개\n", rank.getMatchCount(), rank.getMessage(),
                    rankResult.getOrDefault(rank, 0));
        }
    }

    public void printTotalReturn(double totalReturn) {
        System.out.printf("총 수익률은 %.1f%%입니다.", totalReturn);
    }
}
