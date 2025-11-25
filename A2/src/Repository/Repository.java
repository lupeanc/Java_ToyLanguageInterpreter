package Repository;

import Model.PrgState.PrgState;

import java.util.ArrayList;
import java.util.List;

public class Repository implements IRepository{
    List<PrgState> elems;
    int index=0;

    public Repository(){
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
}
