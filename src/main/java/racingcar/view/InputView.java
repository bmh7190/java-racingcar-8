package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class InputView {

    public List<String> inputCarNames() {
        System.out.println("경주할 자동차의 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        List<String> names = Arrays.stream(input.split(",")).map(String::trim).toList();

        //입력에 대한 검증
        validateCarNames(names);

        return names;
    }

    public int inputTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String count = Console.readLine();

        //입력에 대한 검증
        validateTryCount(count);

        return Integer.parseInt(count);
    }

    private void validateCarNames(List<String> names) {

        if (names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 하나 이상 입력해야 합니다.");
        }

        for (String name : names) {
            if (name.isBlank()) {
                throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
            }
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
            }
        }
    }

    private void validateTryCount(String input) {
        try {
            int count = Integer.parseInt(input);
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}
