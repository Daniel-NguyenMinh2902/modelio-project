package ARP;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ARP.Personne;

public class Repertoire extends Subject {
     ArrayList<Personne> personnes;

    public List<Personne> personne = new ArrayList<Personne> ();

    public void ajouterPersonne(Personne p) {
        personnes.add(p);
        notify_();
    }

    public void supprimerPersonne(Personne p) {
        personnes.remove(p);
        notify_();
    }

    public Personne[] rechercherPersonnesParNom(String nom) {
        ArrayList <Personne> success = new ArrayList<Personne>();
        for (Iterator it = personnes.iterator() ; it.hasNext();) {
            Personne current = (Personne) it.next();
            if (current.getNom().compareTo(nom)==0) success.add(current);
        }
        Personne[] res = new Personne[0];
        return (Personne[]) success.toArray(res);
    }

    public Personne[] listerPersonnes() {
        Personne[] res = new Personne[0];
        return personnes.toArray(res);
    }

    public Repertoire() {
        personnes = new ArrayList<Personne>();
    }

}
