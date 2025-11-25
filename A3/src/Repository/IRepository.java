package Repository;

import Model.MyException.MyException;
import Model.PrgState.PrgState;

import java.io.IOException;

public interface IRepository {
    public void add(PrgState prgState);
    public PrgState getCurrentPrg();
    public void logProgramState(PrgState prgState) throws MyException, IOException;
}
