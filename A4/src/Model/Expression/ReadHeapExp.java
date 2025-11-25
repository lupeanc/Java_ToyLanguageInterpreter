package Model.Expression;

import Model.ADT.Dictionary.IMyDictionary;
import Model.MyException.MyException;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.SymTable.IMySymTable;
import Model.Value.RefValue;
import Model.Value.Value;

public class ReadHeapExp implements Exp{
    private Exp exp;

    public ReadHeapExp(Exp expression){
        this.exp = expression;
    }

    @Override
    public Value eval(IMySymTable<String, Value> table, IHeap<Integer, Value> heap) throws MyException {
        Value value = exp.eval(table, heap);

        int address = ((RefValue) value).getHeapAddress();
        if(!heap.containsKey(address)){
            throw new MyException("The given key address: " + address + " is not defined in the heap\n");
        }

        return heap.getValue(address);
    }

    @Override
    public String toString(){
        return "readHeap("+exp.toString()+")";
    }

}
