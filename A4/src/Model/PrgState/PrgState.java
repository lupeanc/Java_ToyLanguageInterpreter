package Model.PrgState;

import Model.Expression.Exp;
import Model.PrgState.ExeStack.IMyStack;
import Model.PrgState.ExeStack.MyStack;
import Model.PrgState.FileTable.FileTable;
import Model.PrgState.FileTable.IFileTable;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.Heap.MyHeap;
import Model.PrgState.Output.IMyOutput;
import Model.PrgState.Output.MyOutput;
import Model.PrgState.SymTable.IMySymTable;
import Model.PrgState.SymTable.MySymTable;
import Model.Statement.IStatement;
import Model.Value.StringValue;
import Model.Value.Value;

import java.io.BufferedReader;

public class PrgState {
    private IMyStack<IStatement> stack;
    private IMySymTable<String, Value> symTable;
    private IMyOutput<Exp> output;
    IStatement originalProgram;
    private IFileTable<StringValue, BufferedReader> fileTable;
    private IHeap<Integer,Value> heap;

    public PrgState(IStatement s){
        stack = new MyStack<IStatement>();
        symTable = new MySymTable<>();
        output = new MyOutput<>();
        originalProgram = s;
        stack.push(originalProgram);
        fileTable = new FileTable<>();
        heap = new MyHeap<>();
    }

    public PrgState(IMyStack<IStatement> stack,
                    IMySymTable<String, Value> symTable,
                    IMyOutput<Exp> output,
                    IStatement s,
                    IFileTable<StringValue, BufferedReader> fileTable,
                    IHeap<Integer,Value> heap){
        this.stack=stack;
        this.symTable=symTable;
        this.output=output;
        this.originalProgram=s;
        stack.push(originalProgram);
        this.fileTable=fileTable;
        this.heap=heap;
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

    public IFileTable<StringValue, BufferedReader> getFileTable() {
        return fileTable;
    }

    public IHeap<Integer,Value> getHeap(){return this.heap;}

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
        return "-----PROGRAM STATE-----" +
                "\nSTACK\n" + stack.toString() +
                "\nSYM TABLE\n" + symTable.toString() +
                "\nOUTPUT\n" + output.toString() +
                "\n\nFILE TABLE\n"+ fileTable.toString()+
                "\nHEAP\n"+heap.toString()+
//                "\noriginalProgram=" + originalProgram.toString() +
                "\n";
    }
}
