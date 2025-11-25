package Model.PrgState.Output;

public interface IMyOutput<T> {
    void add(T exp);

//    void write();
//
    void clear();
//
    int size();
}
