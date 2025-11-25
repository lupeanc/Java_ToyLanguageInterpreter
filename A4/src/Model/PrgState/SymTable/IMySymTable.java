package Model.PrgState.SymTable;

import Model.MyException.MyException;

import java.util.Collection;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Map;

public interface IMySymTable<S,V> {
    public boolean isSym(S symbol);

    public V getValue(S symbol) throws MyException;

    public void update(S symbol, V value) throws MyException;

    public void add(S symbol, V value) throws MyException;

    Dictionary<S, V> getContent();

    Collection<V> getValues();
}
