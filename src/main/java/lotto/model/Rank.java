package lotto.model;

import java.util.function.BiPredicate;

public enum Rank {
    RANK5(3, 5_000, "일치 (5,000원)",
            (matchCount, hasBonus) -> (matchCount == 3)),
    RANK4(4, 50_000, "일치 (50,000원)",
            (matchCount, hasBonus) -> (matchCount == 4)),
    RANK3(5, 1_500_000, "일치 (1,500,000원)",
            (matchCount, hasBonus) -> (matchCount == 5 && !hasBonus)),
    RANK2(5, 30_000_000, "일치, 보너스 볼 일치 (30,000,000원)",
            (matchCount, hasBonus) -> (matchCount == 5 && hasBonus)),
    RANK1(6, 2_000_000_000, "일치 (2,000,000,000원)",
            (matchCount, hasBonus) -> (matchCount == 6)),
    MISS(0, 0, "", (matchCount, hasBonus) -> false);

    private final int matchCount;
    private final int price;
    private final String message;
    private final BiPredicate<Integer, Boolean> condition;

    Rank(int matchCount, int price, String message, BiPredicate<Integer, Boolean> condition) {
        this.matchCount = matchCount;
        this.price = price;
        this.message = message;
        this.condition = condition;
    }

    public static Rank calculate(int matchCount, boolean hasBonus) {
        for (Rank rank : values()) {
            if (rank.condition.test(matchCount, hasBonus)) {
                return rank;
            }
        }
        return MISS;
    }

    public int getMatchCount() {
        return matchCount;
    }

    public int getPrice() {
        return price;
    }

    public String getMessage() {
        return message;
    }
}
