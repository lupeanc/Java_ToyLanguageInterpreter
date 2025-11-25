package Model.Statement;

import Model.MyException.MyException;
import Model.PrgState.ExeStack.IMyStack;
import Model.PrgState.PrgState;

public class CompStatement implements IStatement {
    IStatement first;
    IStatement second;

    public CompStatement(IStatement f, IStatement s){
        first=f;
        second=s;
    }

       public PrgState execute(PrgState prgstate) throws MyException {
          IMyStack<IStatement> stack=prgstate.getStack();
          stack.push(second);
          stack.push(first);
          return prgstate;
    }

    public String toString(){
        return "("+first.toString()+";"+second.toString()+")";
//        return first.toString() + " " + second.toString();
    }

//    @Override
//    public IStatement deepCopy(){
//        return new CompStatement(first.deepCopy(), second.deepCopy());
//    }




}
