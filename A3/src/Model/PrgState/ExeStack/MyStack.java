package Model.PrgState.ExeStack;

import Model.MyException.MyException;

import java.util.Iterator;
import java.util.Stack;

public class MyStack<T> implements IMyStack<T> {
    private Stack<T> stack;

    public MyStack() {
        stack = new Stack<T>();
    }

    @Override
    public void push(T statement) throws MyException {
        stack.push(statement);
    }

    @Override
    public T pop() throws MyException {
        if (!stack.isEmpty()) return stack.pop();
        else throw new MyException("Stack is empty");
    }

    @Override
    public void clear() {
        stack.clear();
    }

    @Override
    public int size() {
        return stack.size();
    }

    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
//    public String toString() {
//        return stack.toString();
//    }

    public String toString(){
        if(stack.isEmpty()){
            return "[]\n";
        }
        else{
            StringBuilder exeStackStringBuilder = new StringBuilder();
            for (T op : stack) {
                exeStackStringBuilder.append(String.format("%s\n", op));
            }

            return exeStackStringBuilder.toString();
        }
    }
}

