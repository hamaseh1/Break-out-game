package model;
import java.util.Random;

public class Brick {
    private double x;
    private double y;
    private int width;
    private int height;
    private boolean active;
    private Random random = new Random();
    private int hitPoints = random.nextInt(2) + 1;
    public Brick(double x, double y){
        this.x = x;
        this.y = y;
        this.width = 85;
        this.height = 25;
        this.active = true;
    }
    public void destroy(){
        this.active = false;
    }
    public boolean isActive(){
        return active;
    }
    public void hit(){
        if(hitPoints == 2){
            hitPoints = 1;
        }
        else{
            destroy();
        }
    }
    public int getHitPoints(){
        return hitPoints;
    }
    public double getX(){
        return x;
    }
    public  double getY(){
        return y;
    }
    public int getWidth(){
        return width;
    }
    public int getHeight(){
        return height;
    }
}
