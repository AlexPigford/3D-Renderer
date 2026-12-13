import java.awt.*;

public class Edge implements Drawable{
    Point p1, p2;
    Color c;
    public Edge(Point p1, Point p2, Color c){
        this.p1 = p1;
        this.p2 = p2;
        this.c = c;
    }
    public Edge(double x, double y, double z, Point p2, Color c){
        this.p1 = new Point(x,y,z);
        this.p2 = p2;
        this.c = c;
    }
    public Edge(Point p1,double x, double y, double z, Color c){
        this.p2 = new Point(x,y,z);
        this.p1 = p1;
        this.c = c;
    }
    public Edge(double x, double y, double z, double x2, double y2, double z2, Color c){
        this.p1 = new Point(x,y,z);
        this.p2 = new Point(x2,y2,z2);
        this.c = c;
    }
    public void draw(Graphics g){
        if(p1.z <= 0 || p2.z <= 0){
            return;
        }
        Color temp = g.getColor();
        g.setColor(c);
        int x1 = Screen.convertX(p1.scaleX());
        int y1 = Screen.convertY(p1.scaleY());
        int x2 = Screen.convertX(p2.scaleX());
        int y2 = Screen.convertY(p2.scaleY());
        g.drawLine(x1,y1,x2,y2);
        g.setColor(temp);
    }
}