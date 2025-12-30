package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import racingcar.generator.NumberGenerator;

public class RacingGame {
    private final NumberGenerator generator;

    private final List<Car> cars = new ArrayList<>();

    public RacingGame(NumberGenerator generator) {
        this.generator = generator;
    }

    public void race() {
        for (Car car : cars) {
            int number = generator.generate();
            car.move(number);
        }
    }

    public void createCars(List<String> names) {
        for (String name : names) {
            Car car = new Car(name);
            cars.add(car);
        }
    }

    public List<Car> getCars() {
        return List.copyOf(cars);
    }

    public List<String> getWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElseThrow();

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .toList();
    }
}
