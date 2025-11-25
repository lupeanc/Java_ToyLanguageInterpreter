package Model.PrgState.SymTable;

import Model.MyException.MyException;

public interface IMySymTable<S,V> {
    public boolean isSym(S symbol);

    public V getValue(S symbol) throws MyException;

    public void update(S symbol, V value) throws MyException;

    public void add(S symbol, V value) throws MyException;
}
