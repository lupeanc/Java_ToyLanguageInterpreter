package Model.Statement;

import Model.Expression.Exp;
import Model.MyException.MyException;
import Model.PrgState.ExeStack.IMyStack;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.PrgState;
import Model.PrgState.SymTable.IMySymTable;
import Model.Value.BoolValue;
import Model.Value.Value;

public class WhileStatement implements  IStatement{

    private final Exp whileCondition;
    private final IStatement whileBody;

    public WhileStatement(Exp whileCondition, IStatement whileBody){
        this.whileCondition = whileCondition;
        this.whileBody = whileBody;
    }

    @Override
    public PrgState execute(PrgState state) throws MyException {
        IMySymTable<String, Value> symTable = state.getSymTable();
        IMyStack<IStatement> executionStack = state.getStack();
        IHeap<Integer, Value> heap = state.getHeap();

        Value evaluatedExpression = this.whileCondition.eval(symTable, heap);
        if(((BoolValue) evaluatedExpression).getValue()){
            executionStack.push(this);
            //push to the stack the whileBody in order to execute it before the while statement executes again
            executionStack.push(this.whileBody);
        }

        return null;
    }

    @Override
    public String toString(){
        return "while("+whileCondition.toString()+"){ "+whileBody.toString()+" }";
    }

}
