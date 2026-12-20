import java.awt.*;
public class Main{
    public static void main(String[] args){
        Cube c = new Cube(0,0,3,1,Color.GREEN);
        Cube c2 = new Cube(.5,.5,5,2,Color.RED);
        LightSource l = new LightSource(1,1,-1,.5);
        Screen s = new Screen();
        
        for(int i = 0;i<1;i++){
            Cube rand = Cube.randomCube();
            s.addDrawable(rand);
            s.addMoveable(rand);
        }
    }
}