package org.iut.mastermind.domain.partie;

import java.time.temporal.JulianFields;

public record Joueur(String nom) {

    public String getNom() {
        return this.nom;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        var joueur = (Joueur)o;
        return joueur.nom.equalsIgnoreCase(this.nom);
    }

    @Override
    public int hashCode() {
        return nom.hashCode();
    }

}
