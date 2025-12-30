package racingcar.controller;

import java.util.List;
import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class GameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final RacingGame game;

    public GameController(InputView inputView, OutputView outputView, RacingGame racingGame) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.game = racingGame;
    }

    public void play() {
        List<String> names = inputView.inputCarNames();
        int count = inputView.inputTryCount();

        game.createCars(names);

        outputView.printRacingGameHeader();

        for (int i = 0; i < count; i++) {
            game.race();
            outputView.printRoundResult(game.getCars());
        }

        outputView.printWinner(game.getWinners());
    }
}
