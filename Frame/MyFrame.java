import javax.swing.*;
import java.awt.*;

    public class MyFrame extends JFrame{

        public MyFrame(){
            setTitle("My JFrame");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(400, 300);
            setLocation(100,100);
        
            JButton button = new JButton("Click Me!");
            add(button);
            Image img = new ImageIcon("D:\\SUBRINA\\PROJECT\\PICTURES\\JS.png").getImage();
            setIconImage(img);
            setLayout(new FlowLayout());
            setResizable(false);
            setVisible(true);
        }
        public static void main(String[] args) {
            
            new MyFrame();
        }
    }