package Model.PrgState.ExeStack;

import Model.MyException.MyException;

public interface IMyStack<T> {
    void push(T statement) throws MyException;
    T pop() throws MyException;
    void clear();
    int size();
    boolean isEmpty();
}
