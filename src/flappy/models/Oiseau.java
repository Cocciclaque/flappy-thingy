package flappy.models;

import flappy.Principal;
import flappy.utils.Utils;

import java.awt.*;
import java.io.Console;

public class Oiseau extends Sprite{

    protected float gravite = 1.0f;

    private Color couleur;

    private int direction = 1;

    private int speed = 1;

    public Oiseau() {
        largeur = 50;
    }

    public Oiseau(Color color) { largeur = 50; this.couleur = color;}

    public void deplacement(){
        this.y += gravite;
        this.gravite += 0.2;
        this.x += this.speed * this.direction;
    }

    public void dessiner(Graphics2D dessin){
        dessin.setColor(this.couleur);
        dessin.fillOval(x,y, largeur, largeur);
        dessin.setColor(Color.BLACK);
        dessin.fillRect(x+((largeur/5)*4), y+(largeur/3), largeur/5, largeur/5);
    }



    public void saut(){
       this.gravite = -5;
    }

    public void move(float distance) { this.x += distance * this.speed * this.direction;}

    public void switchDirection(int direction) { this.direction = direction;}

    public float getGravite() {
        return gravite;
    }

    public int getDirection() { return direction;}

    public void setGravite(float gravite) {
        this.gravite = gravite;
    }

    @Override
    public Zone[] getZones() {

        Zone bec = new Zone(
                new Point(x+((largeur/5)*4), y+(largeur/3)),
                new Point(x+((largeur/5)*4) + largeur/5, y+(largeur/3)),
                new Point(x+((largeur/5)*4), y+(largeur/3) + largeur/5),
                new Point(x+((largeur/5)*4) + largeur/5, y+(largeur/3) + largeur/5));

        return new Zone[]{bec};
    }
}
