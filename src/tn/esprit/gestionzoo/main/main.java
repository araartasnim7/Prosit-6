package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class main {
    public static void main(String[] args) {


        Animal lion = new Animal("Félin", "Lion", 5, true);
        Animal tigre = new Animal("Félin", "Tigre", 4, true);
        Animal perroquet = new Animal("Oiseau", "Perroquet", 2, false);
        Animal lion2 = new Animal("Félin", "Lion", 6, true);

        Zoo zoo1 = new Zoo("Parc Zoologique", "Tunis");
        Zoo zoo2 = new Zoo("Zoo de Sousse", "Sousse");

        System.out.println("Ajout lion : " + zoo1.addAnimal(lion));
        System.out.println("Ajout tigre : " + zoo1.addAnimal(tigre));
        System.out.println("Ajout perroquet : " + zoo1.addAnimal(perroquet));
        System.out.println("Ajout lion2 (doublon) : " + zoo1.addAnimal(lion2));

        System.out.println("\nAnimaux du Zoo 1 :");
        zoo1.displayAnimals();

        System.out.println("\nRecherche lion → index = " + zoo1.searchAnimal(lion));
        System.out.println("Recherche lion2 (même nom) → index = " + zoo1.searchAnimal(lion2));

        System.out.println("\nSuppression du tigre : " + zoo1.removeAnimal(tigre));
        zoo1.displayAnimals();

        System.out.println("\nZoo plein ? " + zoo1.isZooFull());

        zoo2.addAnimal(new Animal("Félin", "Panthère", 3, true));

        Zoo biggerZoo = Zoo.comparerZoo(zoo1, zoo2);
        System.out.println("\nLe zoo avec le plus d’animaux est : " + biggerZoo.getName());

        System.out.println("\nInformations sur le Zoo 1 :");
        zoo1.displayZoo();



        System.out.println("\n===== Prosit 6 : Gestion des animaux aquatiques =====");


        Dolphin dolphin1 = new Dolphin("Mammifère", "Flipper", 7, true, "Mer", 30.5f);
        Dolphin dolphin2 = new Dolphin("Mammifère", "Echo", 5, true, "Mer", 25.0f);
        Penguin penguin1 = new Penguin("Oiseau", "Pingu", 3, false, "Antarctique", 15.0f);
        Penguin penguin2 = new Penguin("Oiseau", "Skipper", 4, false, "Antarctique", 20.0f);


        zoo1.addAquaticAnimal(dolphin1);
        zoo1.addAquaticAnimal(dolphin2);
        zoo1.addAquaticAnimal(penguin1);
        zoo1.addAquaticAnimal(penguin2);


        System.out.println("\nTous les animaux aquatiques nagent :");
        zoo1.showSwim();


        float maxDepth = zoo1.maxPenguinDepth();
        System.out.println("\nProfondeur maximale des pingouins : " + maxDepth + " m");


        System.out.println("\nNombre par type :");
        zoo1.displayNumberByType();


        System.out.println("\nTest equals() sur animaux aquatiques :");
        Dolphin dolphinClone = new Dolphin("Mammifère", "Flipper", 7, true, "Mer", 30.5f);
        System.out.println("dolphin1.equals(dolphinClone) ? " + dolphin1.equals(dolphinClone));
        System.out.println("penguin1.equals(penguin2) ? " + penguin1.equals(penguin2));
    }
}
