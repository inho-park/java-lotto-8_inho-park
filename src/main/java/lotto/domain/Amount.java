package lotto.domain;

import static lotto.message.ExceptionMessage.EMPTY_EXCEPTION_MESSAGE;
import static lotto.message.ExceptionMessage.AMOUNT_NUMBER_EXCEPTION_MESSAGE;

public class Amount {
    private int money;

    public Amount(String amountInput) {
        validate(amountInput);
        this.money = Integer.parseInt(amountInput);
    }

    private void validate(String amountInput) {
        if (amountInput.isEmpty()) {
            throw new IllegalArgumentException(EMPTY_EXCEPTION_MESSAGE.getMessage());
        }
        try {
            int amount = Integer.parseInt(amountInput);
            if (amount <= 0) {
                throw new IllegalArgumentException(AMOUNT_NUMBER_EXCEPTION_MESSAGE.getMessage());
            } else if (amount % 1000 != 0) {
                throw new IllegalArgumentException(AMOUNT_NUMBER_EXCEPTION_MESSAGE.getMessage());
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(AMOUNT_NUMBER_EXCEPTION_MESSAGE.getMessage());
        }
    }

    public int getCount() {
        return this.money / 1000;
    }
}
