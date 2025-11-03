package lotto.service;

import lotto.domain.Amount;
import lotto.domain.PlayerLotto;
import lotto.domain.WinningLotto;

public class LottoService {
    private Amount amount;
    private PlayerLotto playerLotto;
    private WinningLotto winningLotto;

    public PlayerLotto getPlayerLotto(Amount amount) {
        this.amount = amount;
        this.playerLotto = new PlayerLotto(amount.getCount());
        return playerLotto;
    }

    public void setWinningLotto(WinningLotto winningLotto) {
        this.winningLotto = winningLotto;
    }

}
