import java.util.ArrayList;
import java.util.List;

// Subject Interface
interface Subject {
    void registerObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}

// Observer Interface
interface Observer {
    void update(float temperature, float humidity);
}

// Concrete Subject
class WeatherData implements Subject {
    private List<Observer> observers;
    private float temperature;
    private float humidity;

    public WeatherData() {
        this.observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(temperature, humidity);
        }
    }

    // Method to simulate new weather data arrival
    public void setMeasurements(float temperature, float humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
        measurementsChanged();
    }

    private void measurementsChanged() {
        notifyObservers();
    }
}

// Concrete Observer 1
class CurrentConditionsDisplay implements Observer {
    private float temperature;
    private float humidity;

    @Override
    public void update(float temperature, float humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
        display();
    }

    public void display() {
        System.out.println("Current Conditions: " + temperature + "F degrees and " + humidity + "% humidity.");
    }
}

// Concrete Observer 2
class StatisticsDisplay implements Observer {
    @Override
    public void update(float temperature, float humidity) {
        System.out.println("Statistics: Max/Min/Avg Temperature updated.");
    }
}

public class ObserverPatternDemo {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();

        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay();
        StatisticsDisplay statsDisplay = new StatisticsDisplay();

        // Register observers
        weatherData.registerObserver(currentDisplay);
        weatherData.registerObserver(statsDisplay);

        // Simulate new weather updates (notifying all registered observers)
        System.out.println("--- First Measurement ---");
        weatherData.setMeasurements(80, 65);

        System.out.println("\n--- Second Measurement ---");
        weatherData.setMeasurements(82, 70);

        // Remove one observer
        weatherData.removeObserver(statsDisplay);

        System.out.println("\n--- Third Measurement (after removing StatisticsDisplay) ---");
        weatherData.setMeasurements(78, 90);
    }
}