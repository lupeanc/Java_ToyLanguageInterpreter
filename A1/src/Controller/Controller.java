package Controller;
import Model.IVehicle;
import Model.Car;
import Model.Bike;
import Model.Motorcycle;
import Repository.IRepository;

import java.util.Objects;

public class Controller {
    private IRepository repo;

    public Controller(IRepository repo){
        this.repo=repo;
    }

    public void add(int type, String brand, String id, String color){
        if(type == 1){
            this.repo.addVehicle(new Car(brand, id, color));
        }
        else if(type==2){
            this.repo.addVehicle(new Motorcycle(brand, id, color));
        }
        else if(type == 3){
            this.repo.addVehicle(new Bike(brand, id, color));
        }
    }

    public void remove(int index){
        repo.removeVehicle(index);
    }

    public IVehicle[] getAll(){
        return this.repo.getAll();
    }

    public IVehicle[] getRed(){
        IVehicle[] redVehicles = new IVehicle[this.repo.getSize()-1];
        int current = 0;

        for(int i=0; i<repo.getSize(); i++){
            IVehicle vehicle=this.repo.getAll()[i];
            if (Objects.equals(vehicle.getColor(), "red")) {
                redVehicles[current++] = vehicle;
            }
        }

        return redVehicles;
    }

    public int getSize(){
        return this.repo.getSize();
    }
}
