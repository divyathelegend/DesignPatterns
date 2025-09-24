package FlyWeightPattern;

public class Bullet {

    private int x,y;
    private int velocity;
    private BulletType bulletType;

    public Bullet(int x, int y, int velocity,String color) {
        this.bulletType = BulletTypeFactory.getBulletType(color);
        this.x = x;
        this.y = y;
        this.velocity = velocity;
        System.out.println("Creating bullet at: " + x + ", " + y + " with velocity: " + velocity + " and color: " + color);
    }

    public void display(){
        System.out.println("Bullet at: " + x + ", " + y + " with velocity: " + velocity );
    }

}
