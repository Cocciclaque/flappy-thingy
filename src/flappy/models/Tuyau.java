package flappy.models;

import flappy.Principal;
import flappy.utils.Utils;

import java.awt.*;

public class Tuyau extends Sprite{

    protected int ecartement = 200;
    protected int marge = 50;
    private int life = 3;
    protected int vitesse = 4;
    protected Color couleur3 = Color.GREEN;
    protected Color couleur2 = Color.YELLOW;
    protected Color couleur1 = Color.RED;

    public Tuyau(){
        largeur = 100;
    }
 
    public void deplacement(){
        x -= vitesse;

        if(x < -largeur) {
            life = 3;
            x = Principal.LARGEUR;
            y = Utils.aleatoire(marge + ecartement, Principal.HAUTEUR - marge);
        }
    }

    public int getLife() {return life;}
    public void loseLife() { this.life -= 1;}
    public void dessiner(Graphics2D dessin){
        if(this.life != 0) {
            Color couleur = this.couleur3;
            if (this.life == 2) {
                couleur = couleur2;
            } else if (this.life == 1) {
                couleur = couleur1;
            }
            dessin.setColor(couleur);
            dessin.fillRect(x, y, largeur, Principal.HAUTEUR);
            dessin.fillRect(x, y - ecartement - Principal.HAUTEUR, largeur, Principal.HAUTEUR);
        }
        }

    @Override
    public Zone[] getZones() {

        Zone zoneTuyauBas = new Zone(
                new Point(x, y),
                new Point(x + largeur, y),
                new Point(x, y + Principal.HAUTEUR),
                new Point(x+ largeur, y + Principal.HAUTEUR));

        Zone zoneTuyauHaut = new Zone(
                new Point(x, y - Principal.HAUTEUR),
                new Point(x + largeur, y - Principal.HAUTEUR),
                new Point(x, y - ecartement),
                new Point(x+ largeur, y - ecartement));

        return new Zone[]{zoneTuyauBas, zoneTuyauHaut};
    }
}
