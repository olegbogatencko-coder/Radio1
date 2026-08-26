public class Radio {
    private int currentStation;
    private int currentVolume;
    private int stationCount; // новое поле - сколько всего станций

    // Конструктор без параметров - по умолчанию 10 станций
    public Radio() {
        this(10); // вызываем конструктор с параметром
    }

    // Конструктор с параметром - задаём количество станций
    public Radio(int stationCount) {
        if (stationCount <= 0) {
            this.stationCount = 10; // защита от дурака
        } else {
            this.stationCount = stationCount;
        }
        this.currentStation = 0;
        this.currentVolume = 0;
    }

    // Геттеры
    public int getCurrentStation() {
        return currentStation;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public int getStationCount() {
        return stationCount;
    }

    // Сеттер для станции (с проверкой)
    public void setStation(int station) {
        if (station >= 0 && station < stationCount) {
            this.currentStation = station;
        }
    }

    // Переключение на следующую станцию
    public void next() {
        if (currentStation == stationCount - 1) {
            currentStation = 0;
        } else {
            currentStation++;
        }
    }

    // Переключение на предыдущую станцию
    public void prev() {
        if (currentStation == 0) {
            currentStation = stationCount - 1;
        } else {
            currentStation--;
        }
    }

    // Увеличение громкости
    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume++;
        }
    }

    // Уменьшение громкости
    public void decreaseVolume() {
        if (currentVolume > 0) {
            currentVolume--;
        }
    }
}