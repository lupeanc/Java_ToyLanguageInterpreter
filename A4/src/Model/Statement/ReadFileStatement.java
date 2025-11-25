package Model.Statement;

import Model.Expression.Exp;
import Model.MyException.MyException;
import Model.PrgState.ExeStack.IMyStack;
import Model.PrgState.FileTable.IFileTable;
import Model.PrgState.Heap.IHeap;
import Model.PrgState.PrgState;
import Model.PrgState.SymTable.IMySymTable;
import Model.Type.IntType;
import Model.Type.StringType;
import Model.Value.IntValue;
import Model.Value.StringValue;
import Model.Value.Value;

import java.io.BufferedReader;

public class ReadFileStatement implements IStatement{
    private Exp filePath;
    private String varName;

    public ReadFileStatement(Exp e, String v){
        filePath=e;
        varName=v;
    }

    @Override
    public PrgState execute(PrgState prgstate) throws MyException {
        IMyStack<IStatement> stack = prgstate.getStack();
        IMySymTable<String, Value> symTable = prgstate.getSymTable();
        IFileTable<StringValue, BufferedReader> fileTable=prgstate.getFileTable();
        IHeap<Integer,Value> heap = prgstate.getHeap();

        if(!symTable.isSym(varName)){
            throw new MyException("Variable does not exist!");
        }

        if(!symTable.getValue(varName).getType().equals(new IntType())){
            throw new MyException("Var has to be an int");
        }

        Value filePathValue = filePath.eval(symTable,heap);

        if(!filePathValue.getType().equals(new StringType())){
            throw new MyException("File path not StringType");
        }

        if(!fileTable.isOpen((StringValue) filePathValue)){
            throw new MyException("The file is not defined/opened!");
        }

        try {
            BufferedReader fileBuffer = fileTable.getOpenFile((StringValue) filePathValue);
            String line = fileBuffer.readLine();
            if (line == null)
            {
                symTable.update(this.varName, new IntValue());
            }
            else
            {
                try {
                    symTable.update(this.varName, new IntValue(Integer.parseInt(line)));
                } catch (Exception ignored) {
                    throw new MyException("Cannot read value because EOF has been reached!\n");
                }
            }
        }
        catch(Exception ex){
            throw new MyException("An error has occurred while reading!\n");
        }

        return null;
    }

    @Override
    public String toString(){
        return "readFile(" + this.filePath + "," + this.varName+ ");";
    }
}
