import java.util.ArrayList;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class Screen extends JPanel implements ActionListener{
    ArrayList<Drawable> drawables;
    ArrayList<Moveable> moveables;
    public static final int Height = 800;
    public static final int Width = 800;
    JFrame frame;
    Timer timer;
    public Screen(){
        drawables = new ArrayList<Drawable>();
        moveables = new ArrayList<Moveable>();
        setBackground(Color.BLACK);
        frame = new JFrame("3d Renderer");
        frame.setSize(Height,Width);
        frame.add(this);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        timer = new Timer(1000/60,this);
        timer.start();
        frame.setVisible(true);
    }
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        for(Drawable d : drawables){
            d.draw(g);
        }
    }
    public void actionPerformed(ActionEvent e){
        for(Moveable m : moveables){
            m.moveZ(.1);
            m.rotateY(.1);
        }
        repaint();
    }
    public void addDrawable(Drawable d){
        drawables.add(d);
    }
    public void addMoveable(Moveable m){
        moveables.add(m);
    }
    public static int convertX(double x){
        return (int)(x*400+400);
    }
    public static int convertY(double y){
        return (int)(400-y*400);
    }
}