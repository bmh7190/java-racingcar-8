package racingcar;

import racingcar.controller.GameController;
import racingcar.domain.RacingGame;
import racingcar.generator.NumberGenerator;
import racingcar.generator.RandomNumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {

        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        NumberGenerator generator = new RandomNumberGenerator();
        RacingGame game = new RacingGame(generator);
        
        GameController gameController = new GameController(inputView, outputView, game);

        gameController.play();

    }
}
