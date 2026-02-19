public class Radio {
    private int currentRadioStation;
    private int maxCurrentRadioStation;
    private int minCurrentRadioStation;
    private int currentVolume;
    private int maxCurrentVolume;
    private int minCurrentVolume;

    public Radio() {
        this.maxCurrentRadioStation = 9;
        this.maxCurrentVolume = 100;
    }


    public Radio(int totalStations) {
        this.maxCurrentRadioStation = totalStations - 1;
    }



    public int getCurrentRadioStation() {

        return currentRadioStation;
    }

    public int getMaxCurrentRadioStation() {
        return maxCurrentRadioStation;
    }


    public int getCurrentVolume() {

        return currentVolume;
    }

    public int getMaxCurrentVolume() {
        return currentVolume;
    }

    public int getMinCurrentVolume() {
        return minCurrentVolume;
    }


    public void setCurrentVolume(int newCurrentVolume) {
        if (newCurrentVolume < 0) {
            return;
        }
        if (newCurrentVolume > maxCurrentVolume) {
            return;
        }
        currentVolume = newCurrentVolume;
    }

    public int increaseVolumePlus() {
        if (currentVolume < maxCurrentVolume) {
            currentVolume = currentVolume + 1;
        } else {
            currentVolume = currentVolume;
        }
        return currentVolume;
    }

    public int increaseVolumeMinus() {
        if (currentVolume > 0) {
            currentVolume = currentVolume - 1;
        } else {
            currentVolume = currentVolume;
        }
        return currentVolume;
    }


    public int getMinCurrentRadioStation() {
        return minCurrentRadioStation;
    }

    public void setCurrentRadioStation(int newCurrentRadioStation) {
        if (newCurrentRadioStation < 0) {
            return;
        }
        if (newCurrentRadioStation > maxCurrentRadioStation) {
            return;
        }
        currentRadioStation = newCurrentRadioStation;
    }

    public int nextRadioStation() {
        if (currentRadioStation < maxCurrentRadioStation) {
            currentRadioStation = currentRadioStation + 1;
        } else {
            currentRadioStation = 0;
        }
        return currentRadioStation;
    }

    public int prevRadioStation() {
        if (currentRadioStation > 0) {
            currentRadioStation = currentRadioStation - 1;
        } else {
            currentRadioStation = maxCurrentRadioStation;
        }
        return currentRadioStation;
    }

    public void setMaxCurrentVolume(int maxCurrentVolume) {
    }
}



