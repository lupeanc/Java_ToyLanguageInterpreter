package Model.Expression;

import Model.MyException.MyException;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.SymTable.IMySymTable;
import Model.Value.Value;

public class VarExp implements Exp{
    String id;

    public VarExp(String id){
        this.id=id;
    }
    @Override
    public Value eval(IMySymTable<String, Value> table, IHeap<Integer, Value> heap) throws MyException {
        return table.getValue(id);
    }

    public String toString(){
        return id;
    }
}
