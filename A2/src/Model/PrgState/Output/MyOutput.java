package Model.PrgState.Output;

import java.util.LinkedList;
import java.util.List;

public class MyOutput<T> implements IMyOutput<T>{
    List<T> out;

    public MyOutput(){
        out = new LinkedList<T>();
    }

    public MyOutput(List<T> l){
        out=l;
    }

    @Override
    public void add(T exp) {
        out.add(exp);
    }

    @Override
    public void clear() {
        out.clear();
    }

    @Override
    public int size() {
        return out.size();
    }

    @Override
    public String toString() {
        return out.toString();
    }
}
