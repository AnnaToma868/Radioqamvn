import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RadioTest {
    @Test
    public void shouldSetStation (){
        Radio radio = new Radio ();
        radio.setCurrentRadioStation (5);
        assertEquals (5,radio.getCurrentRadioStation());
    }
    @Test
    public void shouldChangeNextStation (){
        Radio radio = new Radio ();
        radio.setCurrentRadioStation (5);
        radio.next();
        Assertions.assertEquals(6, radio.getCurrentRadioStation());
    }
    @Test
    public void shouldChangePrevStation (){
        Radio radio = new Radio ();
        radio. setCurrentRadioStation(2);
        radio.prev();
        Assertions.assertEquals(1, radio.getCurrentRadioStation());
    }
    @Test
    public void shouldIncreaseVolume () {
        Radio radio = new Radio ();
        radio.increaseVolume();
        Assertions.assertEquals(1,radio.getCurrentVolume());
    }
    @Test
    public void shouldDecreaseVolume () {
        Radio radio = new Radio ();
        radio.increaseVolume();
        radio.increaseVolume();
        radio.decreaseVolume();
        Assertions.assertEquals(1, radio.getCurrentVolume());

    }
    @Test
    public void shouldDefaultMintStation () {
        Radio radio = new Radio ();
        radio.setCurrentRadioStation(9);
        radio.next ();
        Assertions.assertEquals(0, radio.getCurrentRadioStation());
    }
    @Test
    public void shouldDefaultMaxStation (){
        Radio radio = new Radio ();
            radio.setCurrentRadioStation(0);
            radio.prev ();
            Assertions.assertEquals(9,radio.getCurrentRadioStation());
    }
}



