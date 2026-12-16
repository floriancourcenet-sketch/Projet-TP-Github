/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tpgithub;
import java.util.ArrayList;

/**
 *
 * @author flori
 */
public class TPGithub {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Tache> listeTaches = new ArrayList<>();

        listeTaches.add(new Tache("Créer le dépôt GitHub", "Haute"));
        listeTaches.add(new Tache("Développer les classes Java", "Haute"));
        listeTaches.add(new Tache("Rédiger le fichier README.md", "Moyenne"));

        // Marquer la première tâche comme terminée
        listeTaches.get(0).marquerTerminee();

        System.out.println("=== Liste des tâches du projet ===");
        for (Tache t : listeTaches) {
            System.out.println(t);
        }
    }
    
}
