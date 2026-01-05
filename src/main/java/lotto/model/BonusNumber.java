package lotto.model;

import java.util.List;
import lotto.util.ErrorMessage;

public class BonusNumber {
    private final int number;

    public BonusNumber(String input, List<Integer> numbers) {
        this.number = validate(input, numbers);
    }

    public int getNumber() {
        return number;
    }

    private int validate(String input, List<Integer> numbers) {
        validateBlank(input);
        int value = parseInt(input);
        validatePositive(value);
        validateRange(value);
        validateDuplication(value, numbers);

        return value;
    }

    private void validateDuplication(int value, List<Integer> numbers) {
        if (numbers.contains(value)) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATE_NUMBER.getMessage());
        }
    }

    private void validateBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_BLANK.getMessage());
        }
    }

    private int parseInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_NOT_NUMBER.getMessage());
        }
    }

    private void validatePositive(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException(ErrorMessage.NOT_POSITIVE_NUMBER.getMessage());
        }
    }

    private void validateRange(int value) {
        if (value < 1 || value > 45) {
            throw new IllegalArgumentException(ErrorMessage.OUT_LOTTO_RANGE.getMessage());
        }
    }

}
