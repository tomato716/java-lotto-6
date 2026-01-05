package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Lottos {
    private final List<Lotto> lottos = new ArrayList<>();
    private final int ticket;
    private final Map<Rank, Integer> rankResult = new EnumMap<>(Rank.class);
    private double totalReturn;

    public Lottos(int amount) {
        ticket = amount / 1_000;
        buyLotto(ticket);
    }

    public double getTotalReturn() {
        return totalReturn;
    }

    public Map<Rank, Integer> getRankResult() {
        return Map.copyOf(rankResult);
    }

    public List<Lotto> getLottos() {
        return List.copyOf(lottos);
    }

    public int getTicket() {
        return ticket;
    }

    private void buyLotto(int ticket) {
        for (int i = 0; i < ticket; i++) {
            lottos.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
    }

    public void calculateStatistic(WinningNumber winningNumber, BonusNumber bonusNumber) {
        for (Lotto lotto : lottos) {
            int matchWinningNumber = lotto.matchWinningNumber(winningNumber.getNumbers());
            boolean hasBonusNumber = lotto.hasBonusNumber(bonusNumber.getNumber());
            Rank rank = Rank.calculate(matchWinningNumber, hasBonusNumber);
            rankResult.merge(rank, 1, Integer::sum);
        }
    }

    public void calculateTotalReturn(int amount) {
        int totalPrice = 0;
        for (Rank rank : rankResult.keySet()) {
            totalPrice += rank.getPrice() * rankResult.get(rank);
        }
        totalReturn = (double) totalPrice / amount * 100;
    }
}
