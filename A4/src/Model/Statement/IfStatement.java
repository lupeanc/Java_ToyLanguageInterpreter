package Model.Statement;

import Model.Expression.Exp;
import Model.MyException.MyException;
import Model.PrgState.ExeStack.IMyStack;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.PrgState;
import Model.PrgState.SymTable.IMySymTable;
import Model.Type.BoolType;
import Model.Value.BoolValue;
import Model.Value.Value;

public class IfStatement implements IStatement {
    Exp exp;
    IStatement thenStatement;
    IStatement elseStatement;

    public IfStatement(Exp e, IStatement t, IStatement el) {
        exp = e;
        thenStatement = t;
        elseStatement = el;
    }

    @Override
    public PrgState execute(PrgState prgstate) throws MyException {
        IMyStack<IStatement> stack = prgstate.getStack();
        IMySymTable<String, Value> symTable = prgstate.getSymTable();
        IHeap<Integer,Value> heap = prgstate.getHeap();
        Value v = exp.eval(symTable,heap);

        if (!exp.eval(symTable,heap).getType().equals(new BoolType()))
            throw new MyException("Expression is not boolean!");

        BoolValue bv = (BoolValue) exp.eval(symTable,heap);

        if (bv.getValue())
            stack.push(thenStatement);
        else
            stack.push(elseStatement);

        return prgstate;
    }

    public String toString() {
        return String.format("if(%s) then{%s} else{%s}", exp.toString(), thenStatement.toString(), elseStatement.toString());
    }
}

//    @Override
//    public IStatement deepCopy() {
//        return new IfStatement(exp.deepCopy(), thenStatement.deepCopy(), elseStatement.deepCopy());
//    }
//}
