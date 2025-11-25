package Model.Statement;

import Model.MyException.MyException;
import Model.PrgState.PrgState;
import Model.PrgState.SymTable.IMySymTable;
import Model.Type.BoolType;
import Model.Type.IntType;
import Model.Type.StringType;
import Model.Type.Type;
import Model.Value.BoolValue;
import Model.Value.IntValue;
import Model.Value.StringValue;
import Model.Value.Value;

public class VarDeclarationStatement implements IStatement {
    String symbol;
    Type type;

    public VarDeclarationStatement(String n, Type t) {
        symbol = n;
        type = t;
    }

    @Override
    public PrgState execute(PrgState prgstate) throws MyException {
        IMySymTable<String, Value> symTable = prgstate.getSymTable();

        if (symTable.isSym(symbol)) {
            throw new MyException("Variable is already declared");
        }

        if (type.equals(new BoolType())) {
            BoolValue bv = new BoolValue();
            symTable.add(symbol, bv);
        } else if (type.equals(new IntType())) {
            IntValue iv = new IntValue();
            symTable.add(symbol, iv);
        }
        else if (type.equals(new StringType())){
            StringValue sv = new StringValue();
            symTable.add(symbol, sv);
        }
        return prgstate;
    }


    public String toString() {
        return type.toString() + " " + symbol;
    }
}

//    public IStatement deepCopy() {
//        return new VarDeclStatement(new String(name), type.deepCopy());
//    }
//}

