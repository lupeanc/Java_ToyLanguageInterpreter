import Controller.Controller;
import Exceptions.InputException;
import Exceptions.MaxLimitReached;
import Repository.Repository;
import View.View;

public class Main{
    public static void main(String[] args) throws InputException {
        Repository repository = new Repository();
        Controller controller = new Controller(repository);
        View view = new View(controller);

        view.start();
    }
}