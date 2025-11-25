package Model.Statement;

import Model.Expression.Exp;
import Model.MyException.MyException;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.PrgState;
import Model.PrgState.SymTable.IMySymTable;
import Model.Type.Type;
import Model.Value.Value;

public class AssignStatement implements IStatement {
    String id;
    Exp exp;

    public AssignStatement(String ID, Exp e) {
        id = ID;
        exp = e;
    }

    @Override
    public PrgState execute(PrgState prgstate) throws MyException {

        IMySymTable<String, Value> symTable = prgstate.getSymTable();
        IHeap<Integer,Value> heap = prgstate.getHeap();

        if (symTable.isSym(id)) {
            Value value = exp.eval(symTable,heap);
            Type typeID = (symTable.getValue(id)).getType();

            if (value.getType().equals(typeID)) {
                symTable.update(id, value);
            } else {
                throw new MyException("Declared type of variable " + id + " and type of the assigned expression do not match.");
            }
        } else {
            throw new MyException("The used variable " + id + " was not declared before.");
        }

        return prgstate;
    }

    public String toString() {
        return id + " = " + exp.toString();
    }
}

//    @Override
//    public IStatement deepCopy() {
//        return new AssignStatement(id, exp.deepCopy());
//    }
//}
