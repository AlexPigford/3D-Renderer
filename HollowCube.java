import java.awt.Graphics;
import java.awt.Color;

public class HollowCube implements  Moveable{
    Point[] points = new Point[8];
    Triangle[] triangles = new Triangle[12];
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
        triangles[0] = new Triangle(points[0],points[0],points[1],c);
        triangles[1] = new Triangle(points[0],points[0],points[2],c);
        triangles[2] = new Triangle(points[0],points[0],points[4],c);
        triangles[3] = new Triangle(points[1],points[3],points[3],c);
        triangles[4] = new Triangle(points[1],points[5],points[5],c);
        triangles[5] = new Triangle(points[2],points[3],points[3],c);
        triangles[6] = new Triangle(points[2],points[6],points[6],c);
        triangles[7] = new Triangle(points[3],points[7],points[7],c);
        triangles[8] = new Triangle(points[4],points[5],points[5],c);
        triangles[9] = new Triangle(points[4],points[6],points[6],c);
        triangles[10] = new Triangle(points[5],points[7],points[7],c);
        triangles[11] = new Triangle(points[6],points[7],points[7],c);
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
    
    public void draw(Graphics g,double[][] depth){
        for(Triangle e : triangles){
            e.draw(g,depth);
        }
    }
}