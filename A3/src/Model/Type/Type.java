package Model.Type;

import Model.Value.Value;

public interface Type {
    public boolean equals(Object another);
    public Value defaultValue();
    public String toString();
}
