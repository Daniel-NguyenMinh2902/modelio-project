package ARP;

import java.util.ArrayList;
import java.util.List;

public abstract class Subject {
    public List<Observer> observer = new ArrayList<Observer> ();

    public void notify_() {
        for (Observer o : observer)
        	o.update();
    }

    public void attach(final Observer o) {
        observer.add(o);
    }

    public void detach(final Observer o) {
        observer.remove(o);
    }

}
