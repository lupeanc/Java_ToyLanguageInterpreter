package Model.Expression;

import Model.MyException.MyException;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.SymTable.IMySymTable;
import Model.Value.Value;

public interface Exp {
    public Value eval(IMySymTable<String, Value> table, IHeap <Integer, Value> heap) throws MyException;
}
