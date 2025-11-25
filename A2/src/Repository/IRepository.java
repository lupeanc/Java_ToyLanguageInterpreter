package Repository;

import Model.PrgState.PrgState;

public interface IRepository {
    public void add(PrgState prgState);
    public PrgState getCurrentPrg();
}
