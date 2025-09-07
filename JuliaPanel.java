import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.*;
import java.time.*;

public class JuliaPanel extends JPanel
{
    private int xShift, yShift, xZoom, yZoom;
    private double cx = -0.8, cy = -0.15;
    private Instant now, then;
    private ArrayList<JLabel> labels;

    public JuliaPanel(ArrayList<JLabel> label){
        labels = label;
        initialize();
    }
    public void initialize(){
        xShift = 250;
        yShift = 250;
        xZoom = 220;
        yZoom = 220;
        /*xShift = 2350;
        yShift = 550;
        xZoom = 4000;
        yZoom = 4000;*/
    }
    public void paintComponent( Graphics g )
    {
        super.paintComponent(g); // Call JPanel's paintComponent method to paint the background
        drawJulia();
    }

    public void registerButton(int n)
    {
        switch (n) {
            case 0:
                yShift += 20;
                break;
            case 1:
                yShift -= 20;
                break;
            case 2:
                xShift += 20;
                break;
            case 3:
                xShift -= 20;
                break;
            case 4:
                xZoom += 20;
                yZoom += 20;
                break;
            case 5:
                xZoom -= 20;
                yZoom -= 20;
                break;
            case 6:
                initialize();
                break;
            case 7:
                /*then = Instant.now();
                while(xZoom < 2000){
                    now = Instant.now();
                    if (now.compareTo(then.plus(Duration.ofMillis(20))) > 0){
                        xZoom += 20;
                        yZoom += 20;
                        xShift += 12;
                        yShift += 1.5;
                        drawJulia();
                        then = now;
                    }
                }*/
                xShift = 2350;
                yShift = 550;
                xZoom = 4000;
                yZoom = 4000;
                then = Instant.now();
                while(xZoom > 200){
                    now = Instant.now();
                    if (now.compareTo(then.plus(Duration.ofMillis(20))) > 0){
                        /*xZoom -= 30;
                        yZoom -= 30;
                        xShift -= 16;
                        yShift -= 1;*/
                        xZoom -= 50;
                        yZoom -= 50;
                        xShift -= 28;
                        yShift -= 3;
                        drawJulia();
                        then = now;
                    }
                }
                break;
            default:
                break;
        }
        drawJulia();
    }
    public void updateLabel()
    {
        labels.get(0).setText("UD: " + yShift);
        labels.get(1).setText("LR: " + xShift);
        labels.get(2).setText("IO: " + xZoom);
    }
    public void pixelJulia(double x, double y)
    {
        Graphics h = this.getGraphics();
        double newX, newY, temp;
        int iter = 0;
        newX = (x - xShift) / xZoom;
        newY = (y - yShift) / yZoom;
        while (newX * newX + newY * newY < 3) {
            temp = newX * newX - newY * newY + cx;
            newY = newX * newY * 2 + cy;
            newX = temp;
            iter++;
            if (iter == 70){
                break;
            }
        }
        /*if (iter > 20){
            h.setColor(new Color(iter*5,20,100 - iter*1));
        }
        else{
            h.setColor(new Color(iter*11,20,100));
        }*/
        /*if (iter > 20){
            h.setColor(new Color(100 + iter*2,20,120 - iter*1));
        }
        else{
            h.setColor(new Color(iter*7,20,100));
        }*/
        /*if (iter < 20){
            h.setColor(new Color(250,250 - iter*10,250));
        }
        else if (iter < 40){
            h.setColor(new Color(450 - iter*10,50,250));
        }
        else{
            h.setColor(new Color(50,50,650 - iter*10));
        }
        //h.setColor(new Color(iter*5,20,120 - iter*2));*/
        if (iter < 10){
            h.setColor(new Color(250 - iter*20,250,250));
        }
        else if (iter < 20){
            h.setColor(new Color(50,450 - iter*20,250));
        }
        else if (iter < 30){
            h.setColor(new Color(iter*20 - 350,50,250));
        }
        else if (iter < 40){
            h.setColor(new Color(250,50,850 - iter*20));
        }
        else if (iter < 50){
            h.setColor(new Color(250,iter*20 - 750,50));
        }
        else if (iter < 60){
            h.setColor(new Color(1250 - iter*20, 250,50));
        }
        else if (iter < 71){
            h.setColor(new Color(50,1450 - iter*20,50));
        }
        else{
            h.setColor(new Color(150,250,150));
        }
        h.drawRect((int) x,(int) y,1,1);
    }

    public void drawJulia()
    {
        for(double x = 10; x < 490; x+= 1){
            for(double y = 10; y < 490; y+= 1){
                pixelJulia(x,y);
            }
        }
    }
}