package ru.netology.radio;

public class Radio {
    private int currentStation; // допустимо 0..9
    private int currentVolume;  // допустимо 0..100


    public int getCurrentStation() {
        return currentStation;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public void setCurrentStation(int station) {
        if (station < 0 || station > 9) {
            return; // ничего не меняем
        }
        this.currentStation = station;
    }

    public void next() {
        if (currentStation == 9) {
            currentStation = 0;
        } else {
            currentStation++;
        }
    }

    public void prev() {
        if (currentStation == 0) {
            currentStation = 9;
        } else {
            currentStation--;
        }
    }

    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume = currentVolume + 1;
        }
    }

    public void decreaseVolume() {
        if (currentVolume > 0) {
            currentVolume = currentVolume - 1;
        }
    }

    public void setCurrentVolume(int volume) {
        if (volume < 0 || volume > 100) {
            return;
        }
        this.currentVolume = volume;
    }
}