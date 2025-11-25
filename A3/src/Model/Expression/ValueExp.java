package Model.Expression;

import Model.MyException.MyException;
import Model.PrgState.SymTable.IMySymTable;
import Model.Value.Value;

public class ValueExp implements Exp{
    Value e;
    public ValueExp(Value ex){
        e=ex;
    }

    public Value eval(IMySymTable<String, Value> table) throws MyException {
        return e;
    }

    public String toString(){
        return e.toString();
    }
}
