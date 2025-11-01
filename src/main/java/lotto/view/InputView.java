package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Amount;

import static lotto.message.InputMessage.AMOUNT_INPUT_MESSAGE;
import static lotto.message.InputMessage.LOTTO_INPUT_MESSAGE;
import static lotto.message.InputMessage.BONUS_INPUT_MESSAGE;

public class InputView {
    public Amount getAmount() {
        printMessage(AMOUNT_INPUT_MESSAGE.getMessage());
        String amountInput = Console.readLine();
        return new Amount(amountInput);
    }

    public String getWinningLotto() {
        printMessage(LOTTO_INPUT_MESSAGE.getMessage());
        return Console.readLine();
    }

    public String getBonus() {
        printMessage(BONUS_INPUT_MESSAGE.getMessage());
        return Console.readLine();
    }

    private void printMessage(String message) {
        System.out.println(message);
    }
}
