package Model.Value;

import Model.Type.BoolType;
import Model.Type.Type;

public class BoolValue implements Value{
    boolean val;

    public BoolValue(){
        val=false;
    }

    public BoolValue(boolean v){
        val=v;
    }

    public boolean getValue(){
        return val;
    }

    @Override
    public boolean equals(Object another){
        return (another instanceof BoolValue && ((BoolValue)another).getValue() == this.val);
    }

    @Override
    public Type getType(){
        return new BoolType();
    }

    @Override
    public String toString(){
        return Boolean.toString(val);
    }
}
