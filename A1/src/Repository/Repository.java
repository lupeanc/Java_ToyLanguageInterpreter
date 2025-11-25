package Repository;
import Model.Bike;
import Model.Car;
import Model.IVehicle;
import Exceptions.MaxLimitReached;
import Model.Motorcycle;

public class Repository implements IRepository{
    private IVehicle[] vehicles;
    private int capacity=10;
    private int size=0;

    public Repository(){
        this.vehicles=new IVehicle[capacity];
        initRepo();
    }

    public void initRepo(){
        addVehicle(new Car("Mazda Miata", "SB13CLY", "red"));
        addVehicle(new Bike("BMX", "12345", "blue"));
        addVehicle(new Motorcycle("Kawasaki Ninja", "CJ69WLF", "red"));
        addVehicle(new Motorcycle("Yamaha MT7", "VL23WRD", "purple"));
    }

//    private void resize(){
//        IVehicle[] newVehicles = new IVehicle[this.capacity*2];
//        for(int i=0; i<this.capacity; i++) {
//            newVehicles[i] = this.vehicles[i];
//        }
////        System.arraycopy(this.vehicles, 0, newVehicles, 0, this.vehicles.length);
//        this.capacity*=2;
//        this.vehicles=newVehicles;
//    }

    @Override
    public void addVehicle(IVehicle vehicle){
//        if(this.size == this.capacity) {
//            this.resize();
//        }

        ////fixed size array:
        if(this.size < this.capacity) {
            this.vehicles[size++]=vehicle;
        }
        else throw new MaxLimitReached("Max capacity reached");

    }

    @Override
    public void removeVehicle(int index){
        IVehicle[] afterRemove = new IVehicle[10];
        int j=0;
        for(int i=0; i<this.size; i++){
            if(i != index){
                afterRemove[j] = this.vehicles[i];
                j++;
            }
        }
        this.vehicles = afterRemove;
        this.size--;
    }

    @Override
    public IVehicle[] getAll(){
        return this.vehicles;
    }

    @Override
    public int getSize(){
        return this.size;
    }
}


