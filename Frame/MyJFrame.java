import java.awt.*;
import javax.swing.*;
class MyJComponent extends JComponent{
    @Override
    protected void paintComponent(Graphics g){
        //cast Graphics to Graphics2D
        Graphics2D g2d = (Graphics2D) g;

        //Set the drawing color
        g2d.setColor(Color.blue);

        //draw a rectangle
        g2d.fillRect(10, 10, 100, 50);
        
        //Draw an oval
        g2d.setColor(Color.red);
        g2d.fillOval(130, 10, 100, 50);
        
        //Draw a line
        g2d.setColor(Color.red);
        g2d.drawLine(10, 80, 240, 80);

        
        
        //Draw a custom shape
        //g2d.setColor(Color.RED);
        //g2d.fillOval(10, 10, 100, 100);

        //Draw a rounded rectangle
        g2d.setColor(Color.ORANGE);
        g2d.fillRoundRect(10, 100, 100, 50, 20, 20);

        //Draw an arc
        g2d.setColor(Color.CYAN);
        g2d.fillArc(130, 100, 100,50, 0, 180);

        //Draw a polygon
        int[] xPoints = { 10, 30, 50};
        int[] yPoints = { 180, 160, 180};
        g2d.setColor(Color.CYAN);
        
    }
    @Override


public Dimension getPrefferedSize(){
    return new Dimension(200,200);
    //set preffered size of the component
}
}

public class MyJFrame extends JFrame{
    public MyJFrame(){
        setSize(400, 300);
        setLocation(100,100);
        EventQueue.invokeLater(()->{
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            MyJComponent mComponent = new MyJComponent();   
            add(mComponent);
            pack();
            setVisible(true);
        });
        }
        public static void main(String[] args) {
        new MyJFrame();
        }
    }

