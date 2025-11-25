import Controller.Controller;
import Model.Expression.ArithExp;
import Model.Expression.ValueExp;
import Model.Expression.VarExp;
import Model.MyException.MyException;
import Model.PrgState.PrgState;
import Model.Statement.*;
import Model.Type.IntType;
import Model.Value.IntValue;
import Repository.Repository;
import View.View;

import javax.lang.model.type.ArrayType;

public class Main{
    public static void main() throws MyException {
        Repository repo = new Repository();
        Controller controller = new Controller(repo);
        View view = new View(controller);

        view.start();
    }
}
