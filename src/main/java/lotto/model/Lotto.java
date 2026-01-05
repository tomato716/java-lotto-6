package lotto.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.util.ErrorMessage;
import lotto.util.Validator;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        List<Integer> numbersToSort = new ArrayList<>(numbers);
        Collections.sort(numbersToSort);
        this.numbers = numbersToSort;
    }

    public List<Integer> getNumbers() {
        return List.copyOf(numbers);
    }

    private void validate(List<Integer> numbers) {
        validateLottoSize(numbers);
        Validator.validateDuplication(numbers, ErrorMessage.DUPLICATE_NUMBER);
    }

    private static void validateLottoSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.OVER_LOTTO_SIZE.getMessage());
        }
    }

    public int matchWinningNumber(List<Integer> winningNumber) {
        int count = 0;
        for (Integer number : numbers) {
            if (winningNumber.contains(number)) {
                count++;
            }
        }
        return count;
    }

    public boolean hasBonusNumber(int bonusNumber) {
        return numbers.contains(bonusNumber);
    }
}
