package Model;

public class Motorcycle implements IVehicle{
    private String brand;
    private String plate;
    private String color;

    public Motorcycle(String brand, String plate, String color){
        this.brand=brand;
        this.plate=plate;
        this.color=color;
    }

    @Override
    public String getColor(){
        return this.color;
    }

    @Override
    public String toString(){
        return "MOTORCYCLE: " + this.brand + " - " + this.plate + " - " + this.color;
    }

}
