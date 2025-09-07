import java.awt.*;
import java.awt.event.ActionListener;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.awt.event.ActionEvent;

import javax.swing.*;

public class JuliaFrame extends JFrame implements ActionListener
{
    private JuliaPanel panel;
    private ArrayList<JLabel> labels = new ArrayList<JLabel>(3);
    private ArrayList<JButton> buttons = new ArrayList<JButton>(8);
    private String[] names = {"Up", "Down", "Left", "Right", "In", "Out", "Reset", "Animate"};
    public JuliaFrame(String name){
        super(name);
        panel = new JuliaPanel(labels);
        panel.setBackground( Color.WHITE );
        Box bigBox = Box.createHorizontalBox();
        Box buttonBox = Box.createVerticalBox();
        Container c = this.getContentPane();
        c.add(bigBox);
        bigBox.add( panel );
        bigBox.add(Box.createHorizontalStrut(10));
        bigBox.add(buttonBox);
        for (int i = 0; i < 3; i++){
            labels.add(new JLabel("testingidk"));
        }
        for (int i = 0; i < 8; i++){
            buttons.add(new JButton(names[i]));
            buttons.get(i).addActionListener(this);
        }
        for (int i = 0; i < 3; i++){
            buttonBox.add(labels.get(i));
        }
        for (int i = 0; i < 8; i++){
            buttonBox.add(buttons.get(i));
        }
    }
    public void actionPerformed( ActionEvent e )
    {
        JButton b = (JButton)e.getSource();
        panel.registerButton(buttons.indexOf(b));
        panel.updateLabel();
    }
    
    public static void main( String[] args )
    {
        JuliaFrame w = new JuliaFrame( "JuliaSet" );
        w.setBounds(0,0,500,500);
        w.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
        w.setResizable( false );
        w.setVisible( true );
    }
}