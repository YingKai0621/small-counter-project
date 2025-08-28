package view;

import controller.CounterListener;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import model.Counter;

public class CounterView extends JFrame{
    private Counter counterdaica;
    private JButton button_up;
    private JButton button_down;
    private JButton button_reset;
    private JLabel button_value;
    
    public CounterView(){
        this.counterdaica = new Counter();
        this.init();
        this.setVisible(true);
    }
    
    public void init(){
        this.setTitle("Counter");
        
        this.setSize(300, 300);
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.setLocationRelativeTo(null);
        ActionListener ac = new CounterListener(this);
        
        button_up = new JButton("UP");
        button_up.addActionListener(ac);
        button_down = new JButton("DOWN");
        button_down.addActionListener(ac);
        button_reset = new JButton("RESET");
        button_reset.addActionListener(ac);
        button_value = new JLabel(this.counterdaica.getValue()+"", JLabel.CENTER);
        JPanel jpn = new JPanel();
        jpn.setLayout(new BorderLayout());
        jpn.add(button_up, BorderLayout.WEST);
        jpn.add(button_down, BorderLayout.EAST);
        jpn.add(button_value);
        jpn.add(button_reset, BorderLayout.SOUTH);
        
        this.setLayout(new BorderLayout());
        this.add(jpn, BorderLayout.CENTER);
    }

    public void increment(){
        this.counterdaica.increment();
        this.button_value.setText(this.counterdaica.getValue()+"");
    }
     public void decreasement(){
        this.counterdaica.decreasement();
        this.button_value.setText(this.counterdaica.getValue()+"");
    }
     public void reset(){
         this.counterdaica.reset();
         this.button_value.setText(this.counterdaica.getValue()+"");
     }
        
}