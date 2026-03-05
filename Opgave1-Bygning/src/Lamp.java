public class Lamp {
    int watt;
    boolean isOn = false;

    //Konstruktør
    public Lamp(int watt, boolean isOn){
        this.watt = watt;
        this. isOn = isOn;
    }

    //Metoder
    void turnOn(){
        isOn = true;
    }
    void turnOff(){
        isOn = false;
    }
    public String toString(){
        return watt + "W";
    }
}
