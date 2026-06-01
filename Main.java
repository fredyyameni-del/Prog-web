// Fichier : Main.java
class Main {
    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("   SYSTÈME DE GESTION DES COURS - U. NGAOUNDÉRÉ");
        System.out.println("====================================================");

        // 1. Création de quelques cours
        Cours c1 = new Cours("INF211", "Algorithmique et Structures de Données", 6);
        Cours c2 = new Cours("INF221", "Bases de Données", 4);
        Cours c3 = new Cours("MAT121", "Algèbre Linéaire", 5);

        // 2. Création des enseignants
        Enseignant prof1 = new Enseignant("Dr. DJOTIO", "UN-FS-001");
        Enseignant prof2 = new Enseignant("Mme. BELLO", "UN-FS-002");

        // 3. Attribution des cours
        prof1.attribuerCours(c1);
        prof1.attribuerCours(c2);
        prof2.attribuerCours(c3);

        // 4. Affichage
        prof1.afficherInfos();
        prof2.afficherInfos();

        System.out.println("\n====================================================");
        System.out.println("Statut : Données chargées avec succès.");
    }
}