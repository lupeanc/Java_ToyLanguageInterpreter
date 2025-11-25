package Model.Statement;

import Model.MyException.MyException;
import Model.PrgState.PrgState;

import java.io.IOException;

public interface IStatement {
    public PrgState execute(PrgState prgstate) throws MyException, IOException;
}

