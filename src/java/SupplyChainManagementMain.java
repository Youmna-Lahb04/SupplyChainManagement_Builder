
package java;
public class SupplyChainManagementMain {

    public static void main(String[] args) {

        // =============================
        // Test 1 : Affichage de la structure d'une entreprise
        // =============================

        System.out.println("=== Test 1: Affichage de la structure d'une entreprise ===");

        // Création d'une entreprise avec Builder
        Company company1 = Company.builder()
                .ceo("Fatima Zahra")

                // Usine au Maroc : 3 entrepôts
                // stock1, employés1, stock2, employés2, ...
                .factory("Maroc", "500", "50", "300", "40", "200", "30")

                // Usine au Sénégal : 2 entrepôts
                .factory("Senegal", "400", "35", "250", "25")

                .build();

        // Rapport attendu
        String expectedReport1 =
                "FatimaZahra:|M:<Me1:500-50,Me2:300-40,Me3:200-30>, S:<Se1:400-35,Se2:250-25>|";

        // Rapport obtenu
        String actualReport1 = company1.report();

        // Affichage des résultats
        System.out.println("Résultat attendu : " + expectedReport1);
        System.out.println("Résultat obtenu : " + actualReport1);
        System.out.println("Test réussi ? " + expectedReport1.equals(actualReport1));


        // =============================
        // Test 2 : Calcul de la capacité de production totale
        // =============================

        System.out.println("\n=== Test 2: Calcul de la capacité de production totale ===");

        // Création d'une autre entreprise avec Builder
        Company company2 = Company.builder()
                .ceo("Ahmed")

                .factory("Maroc", "500", "50", "300", "40", "200", "30")
                .factory("Senegal", "400", "35", "250", "25")

                .build();

        // Capacité attendue : somme des stocks de tous les entrepôts
        int expectedCapacity = 500 + 300 + 200 + 400 + 250; // = 1650

        // Capacité obtenue
        int actualCapacity = company2.currentProductionCapacity();

        // Affichage des résultats
        System.out.println("Capacité attendue : " + expectedCapacity);
        System.out.println("Capacité obtenue : " + actualCapacity);
        System.out.println("Test réussi ? " + (expectedCapacity == actualCapacity));
    }
}
