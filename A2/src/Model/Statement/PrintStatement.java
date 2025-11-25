package Model.Statement;

import Model.Expression.Exp;
import Model.MyException.MyException;
import Model.PrgState.Output.IMyOutput;
import Model.PrgState.PrgState;

public class PrintStatement implements IStatement {
    Exp exp;

    public PrintStatement(Exp e){
        exp=e;
    }

    @Override
    public PrgState execute(PrgState prgstate) throws MyException {
        IMyOutput<Exp> myOutput = prgstate.getOutput();
        myOutput.add(exp);
        return prgstate;
    }

    public String toString(){
        return "print("+exp.toString()+")";
    }

//    @Override
//    public IStatement deepCopy() {
//        return new PrintStatement(exp.deepCopy());
//    }


}
