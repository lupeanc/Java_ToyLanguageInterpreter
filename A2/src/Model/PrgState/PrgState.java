package Model.PrgState;

import Model.Expression.Exp;
import Model.PrgState.ExeStack.IMyStack;
import Model.PrgState.ExeStack.MyStack;
import Model.PrgState.Output.IMyOutput;
import Model.PrgState.Output.MyOutput;
import Model.PrgState.SymTable.IMySymTable;
import Model.PrgState.SymTable.MySymTable;
import Model.Statement.IStatement;
import Model.Statement.VarDeclarationStatement;
import Model.Value.Value;

public class PrgState {
    private IMyStack<IStatement> stack;
    private IMySymTable<String, Value> symTable;
    private IMyOutput<Exp> output;
    IStatement originalProgram;

    public PrgState(IStatement s){
        stack = new MyStack<IStatement>();
        symTable = new MySymTable<>();
        output = new MyOutput<>();
        originalProgram = s;
        stack.push(originalProgram);
    }

    public PrgState(IMyStack<IStatement> stack, IMySymTable<String, Value> symTable, IMyOutput<Exp> output, IStatement s){
        this.stack=stack;
        this.symTable=symTable;
        this.output=output;
        this.originalProgram=s;
        stack.push(originalProgram);
    }

    public IMyStack<IStatement> getStack(){
        return stack;
    }

    public IMySymTable<String, Value> getSymTable(){
        return symTable;
    }

    public IMyOutput<Exp> getOutput(){
        return output;
    }

    public IStatement getOriginalProgram(){
        return originalProgram;
    }

    public void setStack(IMyStack<IStatement> stack) {
        this.stack = stack;
    }

    public void setSymTable(IMySymTable<String, Value> symTable) {
        this.symTable = symTable;
    }

    public void setOutput(IMyOutput<Exp> output) {
        this.output = output;
    }

    public void setOriginalProgram(IStatement originalProgram) {
        this.originalProgram = originalProgram;
    }

    @Override
    public String toString() {
        return "PrgState{" +
                "\nstack=" + stack.toString() +
                "\nsymTable=" + symTable.toString() +
                "\noutput=" + output.toString() +
                "\noriginalProgram=" + originalProgram.toString() +
                "}\n";
    }
}
