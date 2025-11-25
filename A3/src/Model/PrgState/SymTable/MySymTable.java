package Model.PrgState.SymTable;

import Model.MyException.MyException;

import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Iterator;

public class MySymTable<S,V> implements IMySymTable<S,V>{
    Dictionary<S,V> symTable;

    public MySymTable(){
        symTable= new Hashtable<S,V>();
    }

    public MySymTable(Dictionary<S,V> table){
        symTable=table;
    }

    @Override
    public boolean isSym(S symbol) {
        return symTable.get(symbol)!=null;
    }

    @Override
    public V getValue(S symbol) throws MyException {
        V value = symTable.get(symbol);
        if(value == null) throw new MyException("Symbol does not exist");
        else return value;
    }

    @Override
    public void update(S symbol, V value) throws MyException {
        V oldVal = symTable.get(symbol);
        if(oldVal == null) throw  new MyException("Symbol does not exist");
        else symTable.put(symbol, value);

    }

    @Override
    public void add(S symbol, V value) throws MyException {
        V alreadyExists = symTable.get(symbol);
        if(alreadyExists != null) throw new MyException("Symbol already exists");
        else symTable.put(symbol,value);
    }
//
//    public String toString(){
//        return symTable.toString();
//    }
    @Override
    public String toString(){
        if(symTable.isEmpty()){
            return "[]\n";
        }
        StringBuilder symTableStringBuilder = new StringBuilder();
        for (Iterator<S> it = symTable.keys().asIterator(); it.hasNext(); ) {
            S key = it.next();
            symTableStringBuilder.append(String.format("%s - %s\n", key, symTable.get(key).toString()));
        }
        return symTableStringBuilder.toString();
    }
}
