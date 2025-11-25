package Model.PrgState.FileTable;

public interface IFileTable<F,B> {
    boolean isOpen(F fileName);

    void addOpenFile(F fileName, B bufferedReader);

    B getOpenFile(F fileName);

    void closeFile(F fileName);

}
