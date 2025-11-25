package Model.Statement;

import Model.MyException.MyException;
import Model.PrgState.PrgState;

public interface IStatement {
    public PrgState execute(PrgState prgstate) throws MyException;
}

