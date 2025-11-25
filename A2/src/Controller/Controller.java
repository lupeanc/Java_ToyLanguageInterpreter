package Controller;

import Model.MyException.MyException;
import Model.PrgState.ExeStack.IMyStack;
import Model.PrgState.PrgState;
import Model.Statement.IStatement;
import Repository.IRepository;

public class Controller {
    IRepository repo;

    public Controller(IRepository repo) {
        this.repo = repo;
    }

    public IRepository getRepo() {
        return repo;
    }

    public void addProgram(PrgState prgState){
        repo.add(prgState);
    }

    public PrgState oneStep(PrgState prgState) throws MyException {
        IMyStack<IStatement> stack = prgState.getStack();
        if(stack.isEmpty()){
            throw new MyException("Stack is empty");
        }
        IStatement s = stack.pop();
        return s.execute(prgState);
    }

    public void allSteps() throws MyException{
        PrgState prgState = repo.getCurrentPrg();
        System.out.println(prgState);
        while(!prgState.getStack().isEmpty()){
            oneStep(prgState);
            System.out.println(prgState);
        }
    }
}
