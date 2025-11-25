package Model.Value;

import Model.Type.IntType;
import Model.Type.Type;

public class IntValue implements Value{
    int val;

    public IntValue(){
        val=0;
    }

    public IntValue(int v){
        val=v;
    }

    public int getVal(){
        return val;
    }

    @Override
    public boolean equals(Object another) {
        return (another instanceof IntValue && ((IntValue)another).getVal() == this.val);
    }

    @Override
    public Type getType(){
        return new IntType();
    }

    @Override
    public String toString(){
        return Integer.toString(val);
    }


}



