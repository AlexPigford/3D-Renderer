import java.awt.Graphics;
import java.util.ArrayList;

public interface Drawable{
    public void draw(Graphics g,double[][] depth);
    public void draw(Graphics g,double[][] depth,LightSource l);
    public void draw(Graphics g,double[][] depth,ArrayList<LightSource> ls);
}