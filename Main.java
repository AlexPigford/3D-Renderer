import java.awt.*;
public class Main{
    public static void main(String[] args){
        Cube c = new Cube(0,0,3,1,Color.GREEN);
        
        
        
        Screen s = new Screen();
        for(int i = 0;i<4;i++){
            s.addDrawable(new Cube(-1.5,-1,i+1,1,Color.GREEN));
            s.addDrawable(new Cube(-.5,-1,1+i,1,Color.GREEN));
            s.addDrawable(new Cube(.5,-1,i+1,1,Color.GREEN));
            s.addDrawable(new Cube(1.5,-1,i+1,1,Color.GREEN));
        }
        
    }
}