package Panels;

import javax.swing.*;
import java.awt.*;

public class BackgroundPanel extends JPanel  {
    Image image;
    public BackgroundPanel(String img){
        try {
            image = new ImageIcon(ClassLoader.getSystemResource("Images/" + img)).getImage();
        }catch(NullPointerException ex){
            System.out.println("Image not found!");

        }
    }
    //this is how we draw on the panel
    public void paintComponent(Graphics g){
        //base
        super.paintComponent(g);

        try {


            if (image != null) {
            	//draw the picture to fill the entire panel from corner to corner
                g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
            } else {
                System.out.println("Image not found!");
            }
        }catch(NullPointerException e){
            System.out.println("Image not found!");

        }
    }
}
