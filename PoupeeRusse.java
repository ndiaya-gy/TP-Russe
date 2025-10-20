package ndong.collection;

public class PoupeeRusse {
    private int taille;
    private PoupeeRusse p;
    private PoupeeRusse contient;
    private boolean ouverte;
public PoupeeRusse(int taille) {
        this.taille = taille;
        this.ouverte = false;
        this.p = null;
        this.contient = null;
 }

public void ouvrir() {
        if (p == null) {
            ouverte = true;
    }
 }
public void fermer() {
        if (p== null) {
            ouverte = false;
    }
 }

public void placerDans(PoupeeRusse p) {
        if (p== null && p.contient == null && !ouverte && p.ouverte && taille < p.taille) {
            p.contient = this;
    }
 }

public void sortirDe(PoupeeRusse p) {
        if (p && p.ouverte) {
            p = null;
            p.contient = null;
        }
    }
 }
