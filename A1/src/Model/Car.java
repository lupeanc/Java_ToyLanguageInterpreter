package Model;

public class Car implements IVehicle{
    private String color;
    private String brand;
    private String plate;

    public Car(String brand, String plate, String color){
        this.plate=plate;
        this.brand=brand;
        this.color=color;
    }

    @Override
    public String getColor(){
        return this.color;
    }

    @Override
    public String toString(){
        return "CAR: " + this.brand + " - " + this.plate + " - " + this.color;
    }
}
