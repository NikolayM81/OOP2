import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {
    @Test
    public void  testStation(){
        Radio station = new Radio(30);
        station.setCurrentRadioStation(20);
        int expected = 20;
        int actual = station.getCurrentRadioStation();
        Assertions.assertEquals(expected, actual);

    }


    @Test
    public void setVolume0() {
        Radio radioStation = new Radio();

        radioStation.setCurrentVolume(0);

        int expected = 0;
        int actual = radioStation.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setVolume1() {
        Radio radioStation = new Radio();

        radioStation.setCurrentVolume(1);

        int expected = 1;
        int actual = radioStation.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setVolume99() {
        Radio radioStation = new Radio();

        radioStation.setCurrentVolume(99);

        int expected = 99;
        int actual = radioStation.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setVolume100() {
        Radio radioStation = new Radio();

        radioStation.setCurrentVolume(100);

        int expected = 100;
        int actual = radioStation.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void notSetVolumeAboveMax() {
        Radio radioStation = new Radio();

        radioStation.setCurrentVolume(101);

        int expected = 0;
        int actual = radioStation.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void notSetVolumeUnderMin() {
        Radio radioStation = new Radio();

        radioStation.setCurrentVolume(-1);

        int expected = 0;
        int actual = radioStation.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }


    @Test
    public void increaseVolumePlusAboveMax() {
        Radio radioStation = new Radio();

        radioStation.setCurrentVolume(100);

        int expected = 100;
        int actual = radioStation.increaseVolumePlus();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void increaseVolumePlus() {
        Radio radioStation = new Radio();

        radioStation.setCurrentVolume(99);

        int expected = 100;
        int actual = radioStation.increaseVolumePlus();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void increaseVolumeMinusBelowMin() {
        Radio radioStation = new Radio();

        radioStation.setCurrentVolume(0);

        int expected = 0;
        int actual = radioStation.increaseVolumeMinus();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void increaseVolumeMinus() {
        Radio radioStation = new Radio();

        radioStation.setCurrentVolume(1);

        int expected = 0;
        int actual = radioStation.increaseVolumeMinus();

        Assertions.assertEquals(expected, actual);
    }


    @Test
    public void setRadioStation0() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(0);

        int expected = 0;
        int actual = radioStation.getCurrentRadioStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setRadioStation1() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(1);

        int expected = 1;
        int actual = radioStation.getCurrentRadioStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setRadioStation9() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(9);

        int expected = 9;
        int actual = radioStation.getCurrentRadioStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setRadioStation8() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(8);

        int expected = 8;
        int actual = radioStation.getCurrentRadioStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void notSetRadioStationAboveMax() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(10);

        int expected = 0;
        int actual = radioStation.getCurrentRadioStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void notSetRadioStationBelowMin() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(-1);

        int expected = 0;
        int actual = radioStation.getCurrentRadioStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void nextRadioStationAboveMax() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(9);

        int expected = 0;
        int actual = radioStation.nextRadioStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void nextRadioStation8() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(8);

        int expected = 9;
        int actual = radioStation.nextRadioStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void nextRadioStation0() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(0);

        int expected = 1;
        int actual = radioStation.nextRadioStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void prevRadioStationBelowMin() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(0);

        int expected = 9;
        int actual = radioStation.prevRadioStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void prevRadioStation1() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(1);

        int expected = 0;
        int actual = radioStation.prevRadioStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void prevRadioStation9() {
        Radio radioStation = new Radio();

        radioStation.setCurrentRadioStation(9);

        int expected = 8;
        int actual = radioStation.prevRadioStation();

        Assertions.assertEquals(expected, actual);
    }


}
