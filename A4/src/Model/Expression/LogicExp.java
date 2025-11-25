package Model.Expression;

import Model.MyException.MyException;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.SymTable.IMySymTable;
import Model.Type.BoolType;
import Model.Value.BoolValue;
import Model.Value.Value;

public class LogicExp implements Exp{
    Exp e1;
    Exp e2;
    int op; //1 AND || 2 OR


    @Override
    public Value eval(IMySymTable<String, Value> table, IHeap<Integer, Value> heap) throws MyException {
        Value v1,v2;
        v1= e1.eval(table,heap);
        if(v1.getType().equals(new BoolType())){
            v2=e2.eval(table,heap);
            if(v2.getType().equals(new BoolType())){
                BoolValue i1=(BoolValue) v1;
                BoolValue i2=(BoolValue) v2;
                boolean b1=i1.getValue();
                boolean b2=i2.getValue();

                if(op==1) return new BoolValue(b1 && b2);
                else if (op==2) return new BoolValue(b1 || b2);
                else throw new MyException("Invalid Operation");
            }
            else throw new MyException("Second operand is not bool");
        }
        else throw new MyException("First operand is not bool");
    }
}
