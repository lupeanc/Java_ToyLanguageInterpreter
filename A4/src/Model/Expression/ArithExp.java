package Model.Expression;

import Model.MyException.MyException;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.SymTable.IMySymTable;
import Model.Type.IntType;
import Model.Value.IntValue;
import Model.Value.Value;

public class ArithExp implements Exp{
    // 1 - +
    //2 - -
    //3 - *
    //4 - :
    int op;
    Exp e1;
    Exp e2;

    public ArithExp(int i, Exp e1, Exp e2) {
        op=i;
        this.e1=e1;
        this.e2=e2;
    }

    public Value eval(IMySymTable<String, Value> table, IHeap<Integer, Value> heap){
        Value v1,v2;
        v1=e1.eval(table,heap);

        if(v1.getType().equals(new IntType())){
            v2=e2.eval(table,heap);
            if(v2.getType().equals(new IntType())){
                IntValue i1 = (IntValue) v1;
                IntValue i2 = (IntValue) v2;

                int n1,n2;
                n1 = i1.getVal();
                n2 = i2.getVal();

                if(op==1) {
                    return new IntValue(n1 + n2);}
                else if(op==2) {return new IntValue(n1 - n2);}
                else if(op==3) {return new IntValue(n1 * n2);}
                else if(op==4) {
                    if(n2==0) throw new MyException("Division by 0");
                    else return new IntValue(n1 / n2);
                }
                else throw new MyException("Invalid operation");
            } else throw new MyException("Second operand is not int");
        } else throw new MyException("First operand is not int");
    }


    @Override
    public String toString() {
        if(op==1) return "ArithExp(" +
                "op= +" +
                ", e1=" + e1 +
                ", e2=" + e2 +
                ")";
        if(op==2) return "ArithExp(" +
                "op= -"+
                ", e1=" + e1 +
                ", e2=" + e2 +
                ")";
        if(op==3) return "ArithExp(" +
                "op= *"+
                ", e1=" + e1 +
                ", e2=" + e2 +
                ")";
        if(op==4) return "ArithExp(" +
                "op= /"+
                ", e1=" + e1 +
                ", e2=" + e2 +
                ")";
        return "";
    }
}