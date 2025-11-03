package lotto.controller;

import lotto.domain.Amount;
import lotto.domain.PlayerLotto;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        setPlayerLotto();
    }

    public void setPlayerLotto() {
        Amount amount = inputView.getAmount();
        PlayerLotto playerLotto = new PlayerLotto(amount.getCount());
        outputView.writeLottoList(playerLotto);
    }
}
