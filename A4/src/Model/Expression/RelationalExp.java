package Model.Expression;

import Model.MyException.MyException;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.SymTable.IMySymTable;
import Model.Type.IntType;
import Model.Value.BoolValue;
import Model.Value.IntValue;
import Model.Value.Value;

public class RelationalExp implements Exp{
    private Exp e1;
    private Exp e2;
    String op;

    public RelationalExp(Exp first, Exp second, String operation){
        e1=first;
        e2=second;
        op=operation;
    }

    @Override
    public Value eval(IMySymTable<String, Value> table, IHeap<Integer, Value> heap) throws MyException {
        Value v1,v2;
        v1=e1.eval(table, heap);

        if(v1.getType().equals(new IntType())){
            v2=e2.eval(table,heap);
            if(v2.getType().equals(new IntType())){
                IntValue i1 = (IntValue) v1;
                IntValue i2 = (IntValue) v2;

                int n1,n2;
                n1 = i1.getVal();
                n2 = i2.getVal();

                if(op.equals("<")) {return new BoolValue(n1<n2);}
                else if(op.equals("<=")) {return new BoolValue(n1<=n2);}
                else if(op.equals(">")) {return new BoolValue(n1>n2);}
                else if(op.equals(">=")) {return new BoolValue(n1>=n2);}
                else if(op.equals("==")) {return new BoolValue(n1==n2);}
                else if(op.equals("!=")) {return new BoolValue(n1!=n2);}
                else throw new MyException("Invalid operation");
            } else throw new MyException("Second operand is not int");
        } else throw new MyException("First operand is not int");
    }

    public String toString(){
        return e1.toString()+op+e2.toString();
    }
}
