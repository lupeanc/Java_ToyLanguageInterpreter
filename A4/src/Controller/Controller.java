package Controller;

import Model.MyException.MyException;
import Model.PrgState.ExeStack.IMyStack;
import Model.PrgState.PrgState;
import Model.Statement.IStatement;
import Model.Value.RefValue;
import Model.Value.Value;
import Repository.IRepository;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Controller {
    IRepository repo;

    public Controller(IRepository repo) {
        this.repo = repo;
    }

    public IRepository getRepo() {
        return repo;
    }

    Map<Integer, Value> unsafeGarbageCollector(List<Integer> symTableAddr, Map<Integer,Value> heap){
        return heap.entrySet().stream()
                .filter(e->symTableAddr.contains(e.getKey())).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    List<Integer> getAddrFromSymTable(Collection<Value> symTableValues){
        return symTableValues.stream()
                .filter(v-> v instanceof RefValue)
                .map(v-> {RefValue v1 = (RefValue)v; return v1.getHeapAddress();})
                .collect(Collectors.toList());
    }

    public void addProgram(PrgState prgState){
        repo.add(prgState);
    }

    public PrgState oneStep(PrgState prgState) throws MyException, IOException {
        IMyStack<IStatement> stack = prgState.getStack();
        if(stack.isEmpty()){
            throw new MyException("Stack is empty");
        }
        IStatement s = stack.pop();
        repo.logProgramState(prgState);
        return s.execute(prgState);
    }

    public void allSteps() throws MyException, IOException {
        PrgState prgState = repo.getCurrentPrg();
        System.out.println(prgState);
        while(!prgState.getStack().isEmpty()){
            oneStep(prgState);
            prgState.getHeap().setContent(
                    unsafeGarbageCollector(
                            getAddrFromSymTable(prgState.getSymTable().getValues()), prgState.getHeap().getContent()));
            System.out.println(prgState);
        }
    }

//    public void allStepsString() throws MyException, IOException {
//        PrgState prgState = repo.getCurrentPrg();
//        StringBuilder allSteps = new StringBuilder();
//        while(!prgState.getStack().isEmpty()){
//            oneStep(prgState);
//            System.out.println(prgState);
//        }
//    }
}
