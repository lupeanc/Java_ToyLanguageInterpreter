package Model.Value;

import Model.Type.Type;
import Model.Type.RefType;

public class RefValue implements Value{

    private final int heapAddress;
    public static final int DEFAULT_HEAD_ADDRESS = 0;
    private final Type innerReferencedType;

    public RefValue(Type innerReferencedType){
        this.heapAddress = DEFAULT_HEAD_ADDRESS;
        this.innerReferencedType = innerReferencedType;
    }

    public RefValue(int heapAddress, Type innerReferencedType){
        this.heapAddress = heapAddress;
        this.innerReferencedType = innerReferencedType;
    }

    public int getHeapAddress(){
        return this.heapAddress;
    }

    public String toString(){
        return "("+this.heapAddress+","+innerReferencedType.toString()+")";
    }

    @Override
    public Type getType() {
        return new RefType(this.innerReferencedType);
    }
}