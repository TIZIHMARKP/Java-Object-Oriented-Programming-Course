package inheritance;

public class Bicycle {

    protected int gear;
    protected int speed;

    public Bicycle(int startSpeed, int startGear){
        gear = startGear;
        speed = startSpeed;
    }

    // 3 methods: setGear, applyBrake, speedUP
    public void setGear(int newValue){
        gear = newValue;
    }

    public void applyBrake(int decrement){
        speed -= decrement;
    }

    public void speedUp(int increment){
        speed += increment;
    }
}
