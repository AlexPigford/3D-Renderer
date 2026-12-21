import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

public class Triangle implements Drawable{
    Point p1, p2,p3;
    boolean twoSided;
    Color c;
    public Triangle(Point p1, Point p2, Point p3, Color c,boolean twoSided){
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.c = c;
        this.twoSided = twoSided;
    }

    public Triangle(Point p1, Point p2, Point p3, Color c){
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.c = c;
        twoSided = true;
    }

    public static Triangle randomTriangle(){
        return new Triangle(Point.randomPoint(),Point.randomPoint(),Point.randomPoint(),new Color((int)(Math.random()*128),(int)(Math.random()*128),(int)(Math.random()*128)));
    }

    public static Triangle randomTriangle(boolean twoSided){
        return new Triangle(Point.randomPoint(),Point.randomPoint(),Point.randomPoint(),new Color((int)(Math.random()*128),(int)(Math.random()*128),(int)(Math.random()*128)),twoSided);
    }

    public void draw(Graphics g, double[][] depth){
        if(p1.z <= 0 || p2.z <= 0 || p3.z <= 0){
            return;
        }
        double ax = p2.x-p1.x;
        double bx = p3.x-p1.x;
        double ay = p2.y-p1.y;
        double by = p3.y-p1.y;
        double az = p2.z-p1.z;
        double bz = p3.z-p1.z;
        double nx = ay*bz-az*by;
        double ny = az*bx-ax*bz;
        double nz = ax*by-ay*bx;
        double dotProduct = nx*-p1.x+ny*-p1.y+nz*-p1.z;
        if(!twoSided){

            if(dotProduct>0){
                return;
            }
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
        double area = (xs[1]-xs[0]) * (ys[2]-ys[0]) - (ys[1]-ys[0])*(xs[2]-xs[0]);
        if(minX>maxX || minY>maxY || area == 0){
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
                        double w1 = ((xs[1]-i) * (ys[2]-j) - (ys[1]-j)*(xs[2]-i))/area;
                        double w2 = ((i-xs[0]) * (ys[2]-ys[0]) - (j-ys[0])*(xs[2]-xs[0]))/area;
                        double w3 = ((xs[1]-xs[0]) * (j-ys[0]) - (ys[1]-ys[0])*(i-xs[0]))/area;
                        double z1 = 1/(w1/p1.z+w2/p2.z+w3/p3.z);
                        if(z1 >= 0 && z1 < depth[i][j]){
                            g.fillRect(i,j,1,1);
                            depth[i][j] = z1;
                        }
                    }
                }

            }
        }
        g.setColor(temp);
    }

    public void draw(Graphics g, double[][] depth,LightSource l){
        if(p1.z <= 0 || p2.z <= 0 || p3.z <= 0){
            return;
        }
        double ax = p2.x-p1.x;
        double bx = p3.x-p1.x;
        double ay = p2.y-p1.y;
        double by = p3.y-p1.y;
        double az = p2.z-p1.z;
        double bz = p3.z-p1.z;
        double nx = ay*bz-az*by;
        double ny = az*bx-ax*bz;
        double nz = ax*by-ay*bx;
        double dotProduct = nx*-p1.x+ny*-p1.y+nz*-p1.z;
        if(!twoSided){

            if(dotProduct>0){
                return;
            }
        }
        double cx = (p1.x+p2.x+p3.x)/3.0;
        double cy = (p1.y+p2.y+p3.y)/3.0;
        double cz = (p1.z+p2.z+p3.z)/3.0;
        double lx = l.p.x-cx;
        double ly = l.p.y-cy;
        double lz = l.p.z-cz;
        double ll = Math.sqrt(lx*lx+ly*ly+lz*lz);
        double nl = -Math.sqrt(nx*nx+ny*ny+nz*nz);

        if(nl == 0 || ll == 0){

            return;
        }
        lx /=ll;
        ly /=ll;
        lz /=ll;
        nx/=nl;
        ny/=nl;
        nz/=nl;
        double brightness = l.brightness*(nx*lx+ny*ly+nz*lz);
        brightness = Math.max(0,brightness);
        brightness = Math.min(brightness,1);
        Color temp = g.getColor();
        Color c2 = new Color((int)(c.getRed()*brightness),(int)(c.getGreen()*brightness),(int)(c.getBlue()*brightness));
        g.setColor(c2);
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
        double area = (xs[1]-xs[0]) * (ys[2]-ys[0]) - (ys[1]-ys[0])*(xs[2]-xs[0]);
        if(minX>maxX || minY>maxY || area == 0){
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
                        double w1 = ((xs[1]-i) * (ys[2]-j) - (ys[1]-j)*(xs[2]-i))/area;
                        double w2 = ((i-xs[0]) * (ys[2]-ys[0]) - (j-ys[0])*(xs[2]-xs[0]))/area;
                        double w3 = ((xs[1]-xs[0]) * (j-ys[0]) - (ys[1]-ys[0])*(i-xs[0]))/area;
                        double z1 = 1/(w1/p1.z+w2/p2.z+w3/p3.z);
                        if(z1 >= 0 && z1 < depth[i][j]){
                            g.fillRect(i,j,1,1);
                            depth[i][j] = z1;
                        }
                    }
                }

            }
        }
        g.setColor(temp);
    }

    public void draw(Graphics g, double[][] depth,ArrayList<LightSource> ls){
        if(p1.z <= 0 || p2.z <= 0 || p3.z <= 0){
            return;
        }
        double ax = p2.x-p1.x;
        double bx = p3.x-p1.x;
        double ay = p2.y-p1.y;
        double by = p3.y-p1.y;
        double az = p2.z-p1.z;
        double bz = p3.z-p1.z;
        double nx = ay*bz-az*by;
        double ny = az*bx-ax*bz;
        double nz = ax*by-ay*bx;
        double dotProduct = nx*-p1.x+ny*-p1.y+nz*-p1.z;
        if(!twoSided){

            if(dotProduct>0){
                return;
            }
        }
        double brightness = 0;
        double cx = (p1.x+p2.x+p3.x)/3.0;
        double cy = (p1.y+p2.y+p3.y)/3.0;
        double cz = (p1.z+p2.z+p3.z)/3.0;
        for(LightSource l : ls){

            double lx = l.p.x-cx;
            double ly = l.p.y-cy;
            double lz = l.p.z-cz;
            double ll = Math.sqrt(lx*lx+ly*ly+lz*lz);
            double nl = -Math.sqrt(nx*nx+ny*ny+nz*nz);

            if(nl == 0){

                return;
            }
            if(ll == 0){
                continue;
            }
            lx /=ll;
            ly /=ll;
            lz /=ll;
            double tnx = nx;
            double tny = ny;
            double tnz = nz;
            tnx/=nl;
            tny/=nl;
            tnz/=nl;
            double tempBrightness = l.brightness*(tnx*lx+tny*ly+tnz*lz);
            tempBrightness = Math.max(0,tempBrightness);
            tempBrightness = Math.min(tempBrightness,1);
            brightness+=tempBrightness;
            if(brightness>=1){
                brightness = 1;
                break;
            }
        }

        Color temp = g.getColor();
        Color c2 = new Color((int)(c.getRed()*brightness),(int)(c.getGreen()*brightness),(int)(c.getBlue()*brightness));
        g.setColor(c2);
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
        double area = (xs[1]-xs[0]) * (ys[2]-ys[0]) - (ys[1]-ys[0])*(xs[2]-xs[0]);
        if(minX>maxX || minY>maxY || area == 0){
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
                        double w1 = ((xs[1]-i) * (ys[2]-j) - (ys[1]-j)*(xs[2]-i))/area;
                        double w2 = ((i-xs[0]) * (ys[2]-ys[0]) - (j-ys[0])*(xs[2]-xs[0]))/area;
                        double w3 = ((xs[1]-xs[0]) * (j-ys[0]) - (ys[1]-ys[0])*(i-xs[0]))/area;
                        double z1 = 1/(w1/p1.z+w2/p2.z+w3/p3.z);
                        if(z1 >= 0 && z1 < depth[i][j]){
                            g.fillRect(i,j,1,1);
                            depth[i][j] = z1;
                        }
                    }
                }

            }
        }
        g.setColor(temp);
    }
}