package lotto.controller;

import lotto.domain.Amount;
import lotto.domain.PlayerLotto;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private LottoService lottoService;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        lottoService = new LottoService();
        setPlayerLotto();
        setWinningLotto();
    }

    public void setPlayerLotto() {
        Amount amount = inputView.getAmount();
        PlayerLotto playerlotto = lottoService.getPlayerLotto(amount);
        outputView.writeLottoList(playerlotto);
    }

    public void setWinningLotto() {
        WinningLotto winningLotto = inputView.getWinningLotto();
        lottoService.setWinningLotto(winningLotto);
    }

}
