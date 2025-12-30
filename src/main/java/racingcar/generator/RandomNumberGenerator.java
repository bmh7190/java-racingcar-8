package racingcar.generator;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class RandomNumberGenerator implements NumberGenerator {

    @Override
    public int generate() {
        return pickNumberInRange(0, 9);
    }

}
