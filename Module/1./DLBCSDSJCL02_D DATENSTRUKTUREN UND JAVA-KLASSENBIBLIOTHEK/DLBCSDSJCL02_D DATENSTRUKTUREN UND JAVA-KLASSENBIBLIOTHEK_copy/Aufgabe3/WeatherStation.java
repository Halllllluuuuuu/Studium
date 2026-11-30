// Vorher: package de.beispiel.WetterDaten;
package de.beispiel.wetterdaten;

// Vorher: class weatherstation {}
public class WeatherStation {

    // Vorher: static final int maxRetryCount = 3;
    static final int MAX_RETRY_COUNT = 3;

    // Vorher: operation(firstValue, secondValue);
    static double calculateAverage(double firstValue, double secondValue) {
        return (firstValue + secondValue) / 2.0;
    }

    public static void main(String[] args) {

        // Vorher: double x = 18.5;
        double temperatureInCelsius = 18.5;

        double firstValue = 18.0;
        double secondValue = 20.0;
        double average = calculateAverage(firstValue, secondValue);

        System.out.println(
            "Temperatur in Celsius: " + temperatureInCelsius
        );
        System.out.println("Mittelwert: " + average);
        System.out.println(
            "Maximale Wiederholungsversuche: " + MAX_RETRY_COUNT
        );
    }
}