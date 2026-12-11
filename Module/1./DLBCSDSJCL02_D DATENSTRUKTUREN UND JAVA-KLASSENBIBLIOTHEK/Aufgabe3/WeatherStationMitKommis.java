// Aufgabe 3: Zeigt fünf Benennungsregeln anhand von Vorher-Nachher-Beispielen.
// Die Regeln verbessern die Lesbarkeit; die alten Namen sind nicht allein wegen
// ihrer Schreibweise automatisch ungültiger Java-Code. 1. Paketnamen bestehen
// aus kleingeschriebenen Bestandteilen.
// Vorher: package de.beispiel.WetterDaten;
package de.beispiel.wetterdaten;

// 2. Klassennamen beginnen groß; weitere Wörter beginnen ebenfalls groß. Die
// Datei heißt deshalb passend zur öffentlichen Klasse WeatherStation.java.
// Vorher: class weatherstation {}
public class WeatherStation {

    // 3. Diese Klassenkonstante wird in Großbuchstaben mit Unterstrichen
    // benannt. static ordnet sie der Klasse
    // zu; final verhindert eine neue Zuweisung.
    // Vorher: static final int maxRetryCount = 3;
    static final int MAX_RETRY_COUNT = 3;

    // 4. Methoden beginnen klein und sollen ihre Tätigkeit verständlich
    // benennen. Beide Namen beginnen bereits klein. calculateAverage ist
    // genauer, weil der Name die Berechnung eines Mittelwerts beschreibt.
    // Vorher: operation(firstValue, secondValue);
    /**
     * Berechnet den arithmetischen Mittelwert zweier Messwerte.
     *
     * @param firstValue erster Messwert
     * @param secondValue zweiter Messwert
     * @return Mittelwert der beiden übergebenen Werte
     */
    static double calculateAverage(double firstValue, double secondValue) {
        // Addiert beide Messwerte und teilt die Summe durch zwei.
        return (firstValue + secondValue) / 2.0;
    }

    /**
     * Führt die Benennungsbeispiele mit festen Werten aus.
     *
     * @param args wird in diesem Beispiel nicht verwendet
     */
    public static void main(String[] args) {

        // 5. Variablennamen sollen den Inhalt erkennen lassen.
        // temperatureInCelsius nennt die Messgröße und ihre Einheit. Die
        // Schreibweise beginnt klein; weitere Wörter beginnen groß.
        // Vorher: double x = 18.5;
        double temperatureInCelsius = 18.5;

        // Zwei Beispielwerte für den Aufruf der benannten Berechnungsmethode.
        double firstValue = 18.0;
        double secondValue = 20.0;
        // Übergibt beide Werte und speichert das Ergebnis 19.0 in average.
        double average = calculateAverage(firstValue, secondValue);

        // Gibt die Beispielwerte aus, damit die verwendeten Namen und der
        // Methodenaufruf in einem ausführbaren Programm sichtbar werden.
        System.out.println(
            "Temperatur in Celsius: " + temperatureInCelsius
        );
        System.out.println("Mittelwert: " + average);
        System.out.println(
            "Maximale Wiederholungsversuche: " + MAX_RETRY_COUNT
        );
    }
}