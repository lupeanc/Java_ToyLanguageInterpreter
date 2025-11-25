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
import java.io.FileReader;

public class OpenReadFile implements IStatement{
    private Exp filePath;

    public OpenReadFile(Exp filePath){
        this.filePath=filePath;
    }

    @Override
    public PrgState execute(PrgState prgstate) throws MyException {
        IMyStack<IStatement> stack = prgstate.getStack();
        IMySymTable<String, Value> symTable = prgstate.getSymTable();
        IFileTable<StringValue, BufferedReader> fileTable=prgstate.getFileTable();
        IHeap<Integer,Value> heap = prgstate.getHeap();

        Value filePathValue=this.filePath.eval(symTable,heap);

        if(!filePathValue.getType().equals(new StringType())){
            throw new MyException("File path is not a StringValue");
        }

        if(fileTable.isOpen((StringValue) filePathValue)){
            throw new MyException("This file is already opened!");
        }

        try{
            BufferedReader fileBuffer = new BufferedReader(new FileReader(((StringValue) filePathValue).getVal()));
            fileTable.addOpenFile((StringValue) filePathValue, fileBuffer);
        } catch (Exception e){
            throw new MyException(e.getMessage());
        }
        return null;
    }

    public String toString(){
        return "openRead(" + this.filePath + ");";
    }
}
