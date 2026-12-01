import java.util.HashMap;
import java.util.Comparator;
import java.util.TreeMap;

public class AffectationHashMap {
    private final HashMap<Employe, Departement> affectations = new HashMap<>();

    public void ajouterEmployeDepartement(Employe e, Departement d){
        affectations.put(e, d);
    }

    public void afficherEmployesEtDepartements() {
        affectations.forEach((employe, departement) ->
                System.out.println(employe + " -> " + departement)
        );
    }

    public void supprimerEmploye(Employe e){
        affectations.remove(e);
    }

    public void supprimerEmployeEtDepartement(Employe e, Departement d){
        affectations.remove(e, d);
    }

    public void afficherEmployes(){
        for (Employe employe : affectations.keySet()) {
            System.out.println(employe);
        }
    }

    public void afficherDepartements() {
        for (Departement departement : affectations.values()) {
            System.out.println(departement);
        }
    }

    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }

    public boolean rechercherDepartements(Departement d) {
        return affectations.containsValue(d);
    }

    public TreeMap<Employe, Departement> trierMap() {
        TreeMap<Employe, Departement> affectationsTriees =
                new TreeMap<>(Comparator.comparingInt(Employe::getId));

        affectationsTriees.putAll(affectations);
        return affectationsTriees;
    }




}

