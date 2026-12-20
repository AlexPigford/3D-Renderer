public class LightSource{
    Point p;
    double brightness;
    public LightSource(Point p, double brightness){
        this.p = p;
        this.brightness = brightness;
    }
    public LightSource(double x, double y,double z,double brightness){
        p = new Point(x,y,z);
        this.brightness = brightness;
    }
}