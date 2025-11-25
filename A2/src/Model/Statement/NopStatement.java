package Model.Statement;

import Model.PrgState.PrgState;

public class NopStatement implements IStatement{

    @Override
    public PrgState execute(PrgState prgstate) {
        return prgstate;
    }

//    @Override
//    public IStatement deepCopy() {
//        return new NopStatement();
//    }


    public String toString() {
        return "NopStatement";
    }
}
