public class Point implements Moveable{
    double x, y, z;
    public Point(double x,double y,double z){
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public static Point randomPoint(){
        return new Point(1-Math.random()*2,1-Math.random()*2,Math.random()*5+1);
    }
    
    public void moveX(double x){
        this.x += x;
    }
    
    public void moveY(double y){
        this.y += y;
    }
    
    public void moveZ(double z){
        this.z += z;
    }
    
    public void rotateY(double angle, Point p){
        double dx = x-p.x;
        double dz = z-p.z;
        x = p.x + dx*Math.cos(angle)-dz*Math.sin(angle);
        z = p.z + dx*Math.sin(angle)+dz*Math.cos(angle);
    }
    
    public void rotateY(double angle){
        double dx = x;
        double dz = z;
        x = dx*Math.cos(angle)-dz*Math.sin(angle);
        z = dx*Math.sin(angle)+dz*Math.cos(angle);
    }
    
    public void rotateX(double angle, Point p){
        double dy = y-p.y;
        double dz = z-p.z;
        y = p.y + dy*Math.cos(angle)-dz*Math.sin(angle);
        z = p.z + dy*Math.sin(angle)+dz*Math.cos(angle);
    }
    
    public void rotateX(double angle){
        double dy = y;
        double dz = z;
        y = dy*Math.cos(angle)-dz*Math.sin(angle);
        z = dy*Math.sin(angle)+dz*Math.cos(angle);
    }
    
    public void rotateZ(double angle, Point p){
        double dx = x-p.x;
        double dy = y-p.y;
        x = p.x + dx*Math.cos(angle)-dy*Math.sin(angle);
        y = p.y + dx*Math.sin(angle)+dy*Math.cos(angle);
    }
    
    public void rotateZ(double angle){
        double dx = x;
        double dy = y;
        x = dx*Math.cos(angle)-dy*Math.sin(angle);
        y = dx*Math.sin(angle)+dy*Math.cos(angle);
    }
    
    public double scaleX(){
        if(z>0){
            return x/z;
        }
        return -1;
    }

    public double scaleY(){
        if(z>0){
            return y/z;
        }
        return -1;
    }
    
    public static double scaleX(double x, double z){
        if(z>0){
            return x/z;
        }
        return 100000;
    }
    
    public static double scaleY(double y, double z){
        if(z>0){
            return y/z;
        }
        return 1000000;
    }
    
    public static double scaleX(Point p){
        return p.scaleX();
    }
    
    public static double scaleY(Point p){
        return p.scaleY();
    }
}