package Model.Statement;

import Model.ADT.Dictionary.IMyDictionary;
import Model.Expression.Exp;
import Model.MyException.MyException;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.PrgState;
import Model.PrgState.SymTable.IMySymTable;
import Model.Type.RefType;
import Model.Type.Type;
import Model.Value.RefValue;
import Model.Value.Value;

public class HeapAllocationStatement implements IStatement{
    private final Exp expression;
    private final String variableName;

    public HeapAllocationStatement(String variableName, Exp expression){
        this.variableName = variableName;
        this.expression = expression;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        IMySymTable<String, Value> symTable = state.getSymTable();
        IHeap<Integer, Value> heap = state.getHeap();

        if(!symTable.isSym(variableName)){
            throw new MyException("Variable does not exist!");
        }

        Value expValue = this.expression.eval(symTable, heap);
        RefValue refVal = ((RefValue) symTable.getValue(this.variableName));
        Type innerType = ((RefType) refVal.getType()).getInner();

        int copyAddress = heap.getFirstAvailablePosition();
        heap.insert(copyAddress,expValue);
        symTable.update(this.variableName, new RefValue(copyAddress, innerType));

        return state;
    }

    @Override
    public String toString(){
        String representation = "";
        representation += ("new HeapAlloc(" + this.variableName + ", " + this.expression.toString() + ");");
        return representation;
    }


}
