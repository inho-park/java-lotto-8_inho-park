package lotto.view;


import lotto.domain.Lotto;
import lotto.domain.PlayerLotto;

import static lotto.message.OutputMessage.PURCHASE_OUTPUT_MESSAGE;

public class OutputView {
    private final String LOTTO_FRONT_PARENTHESES = "[";
    private final String LOTTO_REAR_PARENTHESES = "]";


    public void writeLottoList(PlayerLotto playerLotto) {
        System.out.println(playerLotto.size() + PURCHASE_OUTPUT_MESSAGE.getMessage());
        System.out.println(getAllLottoLine(playerLotto));
    }

    private StringBuilder getAllLottoLine(PlayerLotto playerLotto) {
        StringBuilder allLottoLine = new StringBuilder();
        for (int i = 0; i < playerLotto.size(); i++) {
            appendLottoLine(allLottoLine, playerLotto.getLotto(i));
        }
        return allLottoLine;
    }

    private void appendLottoLine(StringBuilder allLottoLine, Lotto lotto) {
        allLottoLine.append(completionOneLottoLine(lotto))
                .append("\n");
    }

    private String completionOneLottoLine(Lotto lotto) {
        return LOTTO_FRONT_PARENTHESES + lotto.toString() + LOTTO_REAR_PARENTHESES;
    }
}
