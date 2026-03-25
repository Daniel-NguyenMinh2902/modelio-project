package IHM;

import ARP.*;
import ARP.Observer;
import ARP.Repertoire;

public class ConcreteObserver extends Observer {
    public Repertoire repertoire;

    public void update() {
        repertoire.listerPersonnes();
    }

}
