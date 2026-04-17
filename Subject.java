import java.util.ArrayList;
import java.util.List;

public abstract class Subject {

    // lista de observadores
    // addObserver();
    // removeObserver();
    // notifyObserver() -> for all o in Observers list o->update()

    List<Observer> observers = new ArrayList<>();

    public abstract void addObserver(Observer o);

    public abstract void removeObserver(Observer o);

    public abstract void notifyObserver();
}
