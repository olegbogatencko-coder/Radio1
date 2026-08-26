import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RadioTest {

    // ----- Тесты для конструкторов -----

    @Test
    void shouldCreateWithDefaultStations() {
        Radio radio = new Radio();
        assertEquals(10, radio.getStationCount());
        assertEquals(0, radio.getCurrentStation());
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void shouldCreateWithCustomStations() {
        Radio radio = new Radio(5);
        assertEquals(5, radio.getStationCount());
    }

    @Test
    void shouldCreateWithZeroStationsAsDefault() {
        Radio radio = new Radio(0);
        assertEquals(10, radio.getStationCount());
    }

    @Test
    void shouldCreateWithNegativeStationsAsDefault() {
        Radio radio = new Radio(-5);
        assertEquals(10, radio.getStationCount());
    }

    // ----- Тесты для установки станции -----

    @Test
    void shouldSetStationInRange() {
        Radio radio = new Radio(5);
        radio.setStation(3);
        assertEquals(3, radio.getCurrentStation());
    }

    @Test
    void shouldNotSetStationAboveMax() {
        Radio radio = new Radio(5);
        radio.setStation(5);
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldNotSetStationBelowZero() {
        Radio radio = new Radio(5);
        radio.setStation(-1);
        assertEquals(0, radio.getCurrentStation());
    }

    // ----- Тесты для next() -----

    @Test
    void shouldNextFromLastToZeroWithDefaultStations() {
        Radio radio = new Radio();
        radio.setStation(9);
        radio.next();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldNextFromLastToZeroWithCustomStations() {
        Radio radio = new Radio(5);
        radio.setStation(4);
        radio.next();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldNextFromMiddle() {
        Radio radio = new Radio(5);
        radio.setStation(2);
        radio.next();
        assertEquals(3, radio.getCurrentStation());
    }

    // ----- Тесты для prev() -----

    @Test
    void shouldPrevFromZeroToLastWithDefaultStations() {
        Radio radio = new Radio();
        radio.setStation(0);
        radio.prev();
        assertEquals(9, radio.getCurrentStation());
    }

    @Test
    void shouldPrevFromZeroToLastWithCustomStations() {
        Radio radio = new Radio(5);
        radio.setStation(0);
        radio.prev();
        assertEquals(4, radio.getCurrentStation());
    }

    @Test
    void shouldPrevFromMiddle() {
        Radio radio = new Radio(5);
        radio.setStation(2);
        radio.prev();
        assertEquals(1, radio.getCurrentStation());
    }

    // ----- Тесты для громкости -----

    @Test
    void shouldIncreaseVolumeUpToHundred() {
        Radio radio = new Radio();
        for (int i = 0; i < 100; i++) {
            radio.increaseVolume();
        }
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void shouldNotIncreaseAboveHundred() {
        Radio radio = new Radio();
        for (int i = 0; i < 101; i++) {
            radio.increaseVolume();
        }
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void shouldDecreaseVolumeDownToZero() {
        Radio radio = new Radio();
        for (int i = 0; i < 50; i++) {
            radio.increaseVolume();
        }
        for (int i = 0; i < 50; i++) {
            radio.decreaseVolume();
        }
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void shouldNotDecreaseBelowZero() {
        Radio radio = new Radio();
        radio.decreaseVolume();
        assertEquals(0, radio.getCurrentVolume());
    }
}