package lotto.message;

public enum ExceptionMessage {
    EMPTY_EXCEPTION_MESSAGE("입력 값이 비어있습니다."),
    AMOUNT_1000_EXCEPTION_MESSAGE("구입금액은 1000원 단위로 입력해주세요."),
    AMOUNT_NUMBER_EXCEPTION_MESSAGE("구입금액은 숫자로만 입력해주세요.");

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
