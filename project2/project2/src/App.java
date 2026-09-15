import java.awt.*;
import javax.swing.JFrame;

public class App {
    public static void main(String[] args) throws Exception {
    System.out.println("welcome to hello world printing");
    int j = 0;
    for (int i = 0 ; i<100 ; i++) {
        System.out.println("Hello, world!");
    }
    JFrame frame = new JFrame("Simple Window");
    frame.setSize(1366, 720);
    frame.createImage(0, 0);
    frame.add(new Frame());
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);

    
    } 

/*     public class DrawingPanel extends Jpanel {
        
    }
*/
}




