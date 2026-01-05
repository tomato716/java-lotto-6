package lotto.util;

import java.util.function.Supplier;

public class RetryHandler {

    public static <T> T retry(Supplier<T> logic) {
        while (true) {
            try {
                return logic.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
