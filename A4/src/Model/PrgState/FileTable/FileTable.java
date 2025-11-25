package Model.PrgState.FileTable;

import java.util.HashMap;
import java.util.Iterator;

public class FileTable<F,B> implements IFileTable<F,B>{
    HashMap<F,B> fileTable;
    
    public FileTable(){
        fileTable=new HashMap<>();
    }

    public FileTable(HashMap<F,B> table){
        fileTable=table;
    }    

    @Override
    public boolean isOpen(F fileName) {
        return fileTable.containsKey(fileName);
    }

    @Override
    public void addOpenFile(F fileName, B bufferedReader) {
        fileTable.put(fileName, bufferedReader);
    }

    @Override
    public B getOpenFile(F fileName) {
        return fileTable.get(fileName);
    }
//TODO: missing a .close()
    @Override
    public void closeFile(F fileName) {
        fileTable.remove(fileName);
    }

    public String toString(){
        if(fileTable.isEmpty()){
            return "[]\n";
        }
        StringBuilder symTableStringBuilder = new StringBuilder();
        for (Iterator<F> it = fileTable.keySet().iterator(); it.hasNext();) {
            F key = it.next();
            symTableStringBuilder.append(String.format("%s\n", key));
        }
        return symTableStringBuilder.toString();
    }
    

}
