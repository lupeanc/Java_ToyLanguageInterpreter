package Repository;

import Model.IVehicle;

public interface IRepository {
    void addVehicle(IVehicle vehicle);
    void removeVehicle(int index);
    IVehicle[] getAll();
    int getSize();
}
