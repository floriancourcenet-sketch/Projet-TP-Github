/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpgithub;

/**
 *
 * @author flori
 */
public class Tache {
    private String titre;
    private String priorite;
    private boolean terminee;

    public Tache(String titre, String priorite) {
        this.titre = titre;
        this.priorite = priorite;
        this.terminee = false;
    }

    public void marquerTerminee() {
        this.terminee = true;
    }

    public boolean isTerminee() {
        return terminee;
    }

    public String getTitre() {
        return titre;
    }

    @Override
    public String toString() {
        String statut = terminee ? "[X]" : "[ ]";
        return statut + " " + titre + " (Priorité : " + priorite + ")";
    }
    
}
