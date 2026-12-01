public class Main {
    public static void main(String[] args) {
        AffectationHashMap gestion = new AffectationHashMap();

        Employe ali = new Employe(2, "Ali");
        Employe sara = new Employe(1, "Sara");

        Departement informatique = new Departement("Informatique");
        Departement finance = new Departement("Finance");

        System.out.println("2 et 3. Ajouter et afficher");
        gestion.ajouterEmployeDepartement(ali, informatique);
        gestion.ajouterEmployeDepartement(sara, informatique);
        gestion.afficherEmployesEtDepartements();

        System.out.println("\n3c. Réaffecter Ali à Finance");
        gestion.ajouterEmployeDepartement(ali, finance);
        gestion.afficherEmployesEtDepartements();

        System.out.println("\n4. Supprimer Ali");
        gestion.supprimerEmploye(ali);
        gestion.afficherEmployesEtDepartements();

        System.out.println("\n5. Supprimer un couple précis");
        gestion.supprimerEmployeEtDepartement(sara, finance);
        System.out.println("Sara après tentative avec Finance : "
                + gestion.rechercherEmploye(sara));

        gestion.supprimerEmployeEtDepartement(sara, informatique);
        System.out.println("Sara après suppression du bon couple : "
                + gestion.rechercherEmploye(sara));

        // On remet les deux affectations pour les derniers tests.
        gestion.ajouterEmployeDepartement(ali, finance);
        gestion.ajouterEmployeDepartement(sara, informatique);

        System.out.println("\n6. Afficher les employés");
        gestion.afficherEmployes();

        System.out.println("\n7. Afficher les départements");
        gestion.afficherDepartements();

        System.out.println("\n8. Rechercher Ali");
        System.out.println(gestion.rechercherEmploye(ali));

        System.out.println("\n9. Rechercher Finance");
        System.out.println(gestion.rechercherDepartement(finance));

        System.out.println("\n10. Trier par identifiant");
        gestion.trierMap().forEach((employe, departement) ->
                System.out.println(employe.getId() + " - " + employe + " -> " + departement)
        );
    }
}