package ru.netology.radio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RadioTest {

    @Test
    @DisplayName("next: 8 -> 9 без зацикливания")
    void nextFrom8To9() {
        Radio r = new Radio();
        r.setCurrentStation(8);
        r.next();
        assertEquals(9, r.getCurrentStation());
    }

    @Test
    @DisplayName("next: 9 -> 0 с зацикливанием")
    void nextFrom9To0() {
        Radio r = new Radio();
        r.setCurrentStation(9);
        r.next();
        assertEquals(0, r.getCurrentStation());
    }

    @Test
    @DisplayName("prev: 1 -> 0 без зацикливания")
    void prevFrom1To0() {
        Radio r = new Radio();
        r.setCurrentStation(1);
        r.prev();
        assertEquals(0, r.getCurrentStation());
    }

    @Test
    @DisplayName("prev: 0 -> 9 с зацикливанием")
    void prevFrom0To9() {
        Radio r = new Radio();
        r.setCurrentStation(0);
        r.prev();
        assertEquals(9, r.getCurrentStation());
    }

    @Test
    @DisplayName("setCurrentStation: принимает границы 0 и 9")
    void setStationBoundsOk() {
        Radio r = new Radio();
        r.setCurrentStation(0);
        assertEquals(0, r.getCurrentStation());
        r.setCurrentStation(9);
        assertEquals(9, r.getCurrentStation());
    }

    @Test
    @DisplayName("setCurrentStation: игнорирует <0")
    void setStationBelowMinIgnored() {
        Radio r = new Radio();
        r.setCurrentStation(5);
        r.setCurrentStation(-1); // игнор
        assertEquals(5, r.getCurrentStation());
    }

    @Test
    @DisplayName("setCurrentStation: игнорирует >9")
    void setStationAboveMaxIgnored() {
        Radio r = new Radio();
        r.setCurrentStation(3);
        r.setCurrentStation(10); // игнор
        assertEquals(3, r.getCurrentStation());
    }

    @Test
    @DisplayName("increaseVolume: 99 -> 100")
    void increaseToMax() {
        Radio r = new Radio();
        r.setCurrentVolume(99);
        r.increaseVolume();
        assertEquals(100, r.getCurrentVolume());
    }

    @Test
    @DisplayName("increaseVolume: при 100 остаётся 100")
    void increaseAtMaxNoChange() {
        Radio r = new Radio();
        r.setCurrentVolume(100);
        r.increaseVolume(); // не меняется
        assertEquals(100, r.getCurrentVolume());
    }

    @Test
    @DisplayName("decreaseVolume: 1 -> 0")
    void decreaseToMin() {
        Radio r = new Radio();
        r.setCurrentVolume(1);
        r.decreaseVolume();
        assertEquals(0, r.getCurrentVolume());
    }

    @Test
    @DisplayName("decreaseVolume: при 0 остаётся 0")
    void decreaseAtMinNoChange() {
        Radio r = new Radio();
        r.setCurrentVolume(0);
        r.decreaseVolume(); // не меняется
        assertEquals(0, r.getCurrentVolume());
    }

    @Test
    @DisplayName("setCurrentVolume: принимает границы 0 и 100")
    void setVolumeBoundsOk() {
        Radio r = new Radio();
        r.setCurrentVolume(0);
        assertEquals(0, r.getCurrentVolume());
        r.setCurrentVolume(100);
        assertEquals(100, r.getCurrentVolume());
    }

    @Test
    @DisplayName("setCurrentVolume: игнорирует <0")
    void setVolumeBelowMinIgnored() {
        Radio r = new Radio();
        r.setCurrentVolume(50);
        r.setCurrentVolume(-1); // игнор
        assertEquals(50, r.getCurrentVolume());
    }

    @Test
    @DisplayName("setCurrentVolume: игнорирует >100")
    void setVolumeAboveMaxIgnored() {
        Radio r = new Radio();
        r.setCurrentVolume(20);
        r.setCurrentVolume(101); // игнор
        assertEquals(20, r.getCurrentVolume());
    }
}