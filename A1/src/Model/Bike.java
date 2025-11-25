package Model;

public class Bike implements IVehicle{
    private String color;
    private String brand;
    private String ID;

    public Bike(String brand, String ID, String color){
        this.brand=brand;
        this.color=color;
        this.ID=ID;
    }

    @Override
    public String getColor(){
        return this.color;
    }

    @Override
    public String toString(){
        return "BIKE: " + this.brand + " - " + this.ID + " - " + this.color;
    }
}
