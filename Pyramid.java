import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

public class Pyramid implements Drawable, Moveable{
    Point center;
    Point[] points;
    Triangle[] triangles;
    double length;
    Color c;
    public Pyramid(double x, double y,double z,double length, Color c){
        center = new Point(x,y,z);
        points = new Point[5];
        this.length = length;
        this.c = c;
        double half = length/2;
        points[0] = new Point(x,y+half,z);
        points[1] = new Point(x+half,y-half,z+half);
        points[2] = new Point(x-half,y-half,z+half);
        points[3] = new Point(x+half,y-half,z-half);
        points[4] = new Point(x-half,y-half,z-half);
        triangles = new Triangle[6];
        triangles[0] = new Triangle(points[0],points[1],points[2],c,true);
        triangles[1] = new Triangle(points[0],points[2],points[4],c,true);
        triangles[2] = new Triangle(points[0],points[3],points[4],c,true);
        triangles[3] = new Triangle(points[0],points[1],points[3],c,true);
        triangles[4] = new Triangle(points[1],points[2],points[4],c,true);
        triangles[5] = new Triangle(points[1],points[4],points[3],c,true);
    }
    
    public static Pyramid randomPyramid(){
        return new Pyramid(1-Math.random()*2,1-Math.random()*2,Math.random()*5+1,Math.random(),new Color((int)(Math.random()*128),(int)(Math.random()*128),(int)(Math.random()*128)));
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
        for(Triangle t : triangles){
            t.draw(g,depth);
        }
    }
    
    public void draw(Graphics g,double[][] depth,LightSource l){
        for(Triangle t : triangles){
            t.draw(g,depth,l);
        }
    }
    
    public void draw(Graphics g,double[][] depth,ArrayList<LightSource> ls){
        for(Triangle t : triangles){
            t.draw(g,depth,ls);
        }
    }
}