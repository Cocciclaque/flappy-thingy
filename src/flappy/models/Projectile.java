package flappy.models;

import java.awt.*;

public class Projectile extends Sprite{
    private Color couleur;

    private int direction = 1;

    private int speed = 5;

    public Projectile(int direction) {
        largeur = 10; this.direction = direction;
    }

    public Projectile(int x, int y, int direction, Color color) { this.x = x; this.y = y; this.direction = direction; largeur = 10; this.couleur = color;}

    public void deplacement(){
        this.x += this.speed * this.direction;
    }

    public void dessiner(Graphics2D dessin){
        dessin.setColor(this.couleur);
        dessin.fillRect(x,y, largeur, largeur);
    }

    public void move(int distance) { this.x += distance * this.speed * this.direction;}

}
