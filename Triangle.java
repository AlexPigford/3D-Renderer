import java.awt.Color;
import java.awt.Graphics;

public class Triangle implements Drawable{
    Point p1, p2, p3;
    Color c;
    public Triangle(Point p1, Point p2, Point p3, Color c){
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.c = c;
    }

    public void draw(Graphics g){
        if(p1.z <= 0 || p2.z <= 0 || p3.z <= 0){
            return;
        }
        Color temp = g.getColor();
        g.setColor(c);

        int[] xs = {Screen.convertX(p1.scaleX()),Screen.convertX(p2.scaleX()),Screen.convertX(p3.scaleX())};
        int[] ys = {Screen.convertY(p1.scaleY()),Screen.convertY(p2.scaleY()),Screen.convertY(p3.scaleY())};
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        for(int i : xs){
            minX = Math.min(minX,i);
            maxX = Math.max(maxX,i);
        }
        for(int i : ys){
            minY = Math.min(minY,i);
            maxY = Math.max(maxY,i);
        }
        minX = Math.max(0,minX);
        minY = Math.max(0,minY);
        maxX = Math.min(Screen.Width-1,maxX);
        maxY = Math.min(Screen.Height-1,maxY);
        if(minX>maxX || minY>maxY || (xs[1]-xs[0]) * (ys[2]-ys[0]) - (ys[1]-ys[0])*(xs[2]-xs[0]) == 0){
            g.setColor(temp);
            return;
        }
        for(int i = minX; i<= maxX;i++){
            for(int j = minY;j<=maxY;j++){
                double a = Math.signum((j-ys[1])*(xs[0]-xs[1])+(xs[1]-i)*(ys[0]-ys[1]));
                double b = Math.signum((j-ys[2])*(xs[1]-xs[2])+(xs[2]-i)*(ys[1]-ys[2]));

                if(a== 0){
                    a = b;
                }
                if(a == b){
                    double c = Math.signum((j-ys[0])*(xs[2]-xs[0])+(xs[0]-i)*(ys[2]-ys[0]));
                    if(a == 0 || a == c || c == 0){
                        g.fillRect(i,j,1,1);
                    }
                }

            }
        }
        g.setColor(temp);
    }
}