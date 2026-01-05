package lotto.controller;

import java.util.Map;
import lotto.model.Amount;
import lotto.model.BonusNumber;
import lotto.model.Lottos;
import lotto.model.Rank;
import lotto.model.WinningNumber;
import lotto.util.RetryHandler;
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
        Amount amount = RetryHandler.retry(() -> new Amount(inputView.readAmount()));
        Lottos lottos = new Lottos(amount.getValue());

        outputView.printBuyTicket(lottos.getTicket());
        outputView.printBoughtLottos(lottos.getLottos());

        WinningNumber winningNumber = RetryHandler.retry(() -> new WinningNumber(inputView.readWinningNumber()));
        BonusNumber bonusNumber = RetryHandler.retry(
                () -> new BonusNumber(inputView.readBonusNumber(), winningNumber.getNumbers()));

        lottos.calculateStatistic(winningNumber, bonusNumber);
        Map<Rank, Integer> rankResult = lottos.getRankResult();

        outputView.printRankResult(rankResult);
        lottos.calculateTotalReturn(amount.getValue());
        outputView.printTotalReturn(lottos.getTotalReturn());
    }
}