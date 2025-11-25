package Repository;

import Model.MyException.MyException;
import Model.PrgState.PrgState;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Repository implements IRepository{
    List<PrgState> elems;
    private String logFileName;
    int index=0;

    public Repository(String logFileName){
        this.logFileName=logFileName;
        elems = new ArrayList<PrgState>();
    }

    public Repository(List<PrgState> elems) {
        this.elems = elems;
    }

    public List<PrgState> getElems() {
        return elems;
    }

    public void setElems(List<PrgState> elems) {
        this.elems = elems;
    }

    @Override
    public void add(PrgState prgState) {
        elems.add(elems.size(), prgState);
    }

    @Override
    public PrgState getCurrentPrg() {
        return elems.get(index++);
    }

    @Override
    public void logProgramState(PrgState prgState) throws MyException, IOException {
        PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFileName,true)));
        logFile.println(prgState);
        logFile.close();
    }
}
