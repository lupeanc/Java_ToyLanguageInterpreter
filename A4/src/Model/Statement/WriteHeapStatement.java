package Model.Statement;

import Model.Expression.Exp;
import Model.MyException.MyException;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.PrgState;
import Model.PrgState.SymTable.IMySymTable;
import Model.Value.RefValue;
import Model.Value.Value;

import java.io.IOException;

public class WriteHeapStatement implements IStatement{
    String heapAddress;
    Exp exp;

    public WriteHeapStatement(String variableName, Exp expression){
        this.heapAddress = variableName;
        this.exp = expression;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException, IOException {
        IMySymTable<String, Value> symTable = state.getSymTable();
        IHeap<Integer, Value> heap = state.getHeap();
        if(!symTable.isSym(heapAddress)){
            throw new MyException("Variable does not exist!");
        }

        Value value = symTable.getValue(this.heapAddress);
        RefValue refValue = (RefValue) value;
        int address = refValue.getHeapAddress();

        if(!heap.containsKey(address)){
            throw new MyException("The given key address: " + address + " is not defined in the heap\n");
        }

        Value expressionValue = this.exp.eval(symTable, heap);

        heap.update(address, expressionValue);

        return state;
    }

    @Override
    public String toString(){
        String representation = "";
        representation += ("writeHeap(" + this.heapAddress + ", " + this.exp.toString() + ");");
        return representation;
    }

}
