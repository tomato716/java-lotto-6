package lotto.util;

public enum ErrorMessage {
    INPUT_BLANK("빈값이나 공백을 입력할 수 없습니다."),
    INPUT_NOT_NUMBER("숫자가 아닌 값을 입력했습니다."),
    NOT_POSITIVE_NUMBER("양수가 아닌 값을 입력했습니다."),
    INVALID_AMOUNT_UNIT("구입 금액은 1,000원으로 나누어 떨어져야 합니다."),
    OVER_LOTTO_SIZE("로또 번호는 6개이어야 합니다."),
    DUPLICATE_NUMBER("중복된 번호가 있습니다."),
    OUT_LOTTO_RANGE("번호가 1~45를 벗어났습니다.");

    private static final String PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return PREFIX + message;
    }
}