import java.awt.*;
public class Main{
    public static void main(String[] args){
        Cube c = new Cube(0,0,3,1,Color.GREEN);
        Cube c2 = new Cube(.5,.5,5,2,Color.RED);
        Screen s = new Screen();
        s.addDrawable(c2);
        s.addDrawable(c);
        s.addMoveable(c);
    }
}