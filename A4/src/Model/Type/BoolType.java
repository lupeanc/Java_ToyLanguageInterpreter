package Model.Type;

import Model.Value.BoolValue;
import Model.Value.Value;

public class BoolType implements Type{
    @Override
    public boolean equals(Object another){
        return (another instanceof BoolType);
    }

    @Override
    public Value defaultValue() {
        return new BoolValue();
    }

    @Override
    public String toString(){
        return "bool";
    }
}
