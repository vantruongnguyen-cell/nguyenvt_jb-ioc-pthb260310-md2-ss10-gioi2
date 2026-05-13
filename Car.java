package baigioi2;

public class Car {
    int currentSpeed;

    public void accelerate(){
        this.currentSpeed += 10;
        System.out.println("Car accelerates by default: +10 km/h");
    }
    public void accelerate(int speed){
        this.currentSpeed += speed;
        System.out.println("Car accelerates by " +speed+ " km/h");
    }
    public void accelerate(int speed, int seconds){
        int increase = speed * seconds;
        this.currentSpeed += increase;
        System.out.println("Car accelerates by " +increase + " km/h (speed x time)");
    }
    public void printStatus(){
        System.out.println("Current speed: "+ currentSpeed+" km/h" );
    }
}
