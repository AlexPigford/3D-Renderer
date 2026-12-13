import java.awt.Graphics;
import java.awt.Color;

public class HollowCube implements Drawable, Moveable{
    Point[] points = new Point[8];
    Edge[] edges = new Edge[12];
    Point center;
    double length;
    Color c;
    public HollowCube(double x, double y, double z, double l, Color c){
        this.c = c;
        center = new Point(x,y,z);
        length = l;
        double half = l/2;
        points[0] = new Point(x-half,y-half,z-half);
        points[1] = new Point(x+half,y-half,z-half);
        points[2] = new Point(x-half,y+half,z-half);
        points[3] = new Point(x+half,y+half,z-half);
        points[4] = new Point(x-half,y-half,z+half);
        points[5] = new Point(x+half,y-half,z+half);
        points[6] = new Point(x-half,y+half,z+half);
        points[7] = new Point(x+half,y+half,z+half);
        edges[0] = new Edge(points[0],points[1],c);
        edges[1] = new Edge(points[0],points[2],c);
        edges[2] = new Edge(points[0],points[4],c);
        edges[3] = new Edge(points[1],points[3],c);
        edges[4] = new Edge(points[1],points[5],c);
        edges[5] = new Edge(points[2],points[3],c);
        edges[6] = new Edge(points[2],points[6],c);
        edges[7] = new Edge(points[3],points[7],c);
        edges[8] = new Edge(points[4],points[5],c);
        edges[9] = new Edge(points[4],points[6],c);
        edges[10] = new Edge(points[5],points[7],c);
        edges[11] = new Edge(points[6],points[7],c);
    }
    
    public void moveX(double x){
        
        center.x +=x;
        for(Point p : points){
            p.moveX(x);
        }
    }
    
    public void moveY(double y){
        center.y+=y;
        for(Point p : points){
            p.moveY(y);
        }
    }
    
    public void moveZ(double z){
        center.z+=z;
        for(Point p : points){
            p.moveZ(z);
        }
    }
    
    public void rotateY(double angle){
        for(Point p : points){
            p.rotateY(angle,center);
        }
    }
    
    public void rotateY(double angle, Point p){
        for(Point p1 : points){
            p1.rotateY(angle,p);
        }
        center.rotateY(angle,p);
    }
    
    public void rotateX(double angle){
        for(Point p : points){
            p.rotateX(angle,center);
        }
    }
    
    public void rotateX(double angle, Point p){
        for(Point p1 : points){
            p1.rotateX(angle,p);
        }
        center.rotateX(angle,p);
    }
    
    public void rotateZ(double angle){
        for(Point p : points){
            p.rotateZ(angle,center);
        }
    }
    
    public void rotateZ(double angle, Point p){
        for(Point p1 : points){
            p1.rotateZ(angle,p);
        }
        center.rotateZ(angle,p);
    }
    
    public void draw(Graphics g){
        for(Edge e : edges){
            e.draw(g);
        }
    }
}