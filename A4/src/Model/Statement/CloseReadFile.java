package Model.Statement;

import Model.Expression.Exp;
import Model.MyException.MyException;
import Model.PrgState.ExeStack.IMyStack;
import Model.PrgState.FileTable.IFileTable;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.PrgState;
import Model.PrgState.SymTable.IMySymTable;
import Model.Type.StringType;
import Model.Value.StringValue;
import Model.Value.Value;

import java.io.BufferedReader;
import java.io.IOException;

public class CloseReadFile implements IStatement{
    Exp filePath;

    public CloseReadFile(Exp filePath){
        this.filePath=filePath;
    }

    @Override
    public PrgState execute(PrgState prgstate) throws MyException, IOException {
        IMyStack<IStatement> stack = prgstate.getStack();
        IMySymTable<String, Value> symTable = prgstate.getSymTable();
        IFileTable<StringValue, BufferedReader> fileTable=prgstate.getFileTable();
        IHeap<Integer,Value> heap = prgstate.getHeap();

        Value filePathValue = filePath.eval(symTable,heap);
        if(!filePathValue.getType().equals(new StringType())){
            throw new MyException("File path is not a StringValue");
        }

        if(!fileTable.isOpen((StringValue) filePathValue)){
            throw new MyException("This file is not in the file table");
        }

        BufferedReader fileBuffer = fileTable.getOpenFile((StringValue) filePathValue);
        fileBuffer.close();
        fileTable.closeFile((StringValue) filePathValue);

        return null;
    }

    public String toString(){
        return "closeRead(" + this.filePath + ");";
    }
}
