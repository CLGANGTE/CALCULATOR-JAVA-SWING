package calculator;


import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculators {
   int boardWith=360;
   int boardHeight=540;

   Color customLightGray = new Color(212,212,210);
    Color customDarkGray = new Color(80,80,80);
    Color customBlack = new Color(28,28,28);
    Color customOrange = new Color(255,149,0);

    String [] buttonValues = {
            "AC","+/-","%","÷",
            "7","8","9","x",
            "4", "5","6","-",
            "1","2","3","+",
            "0",".","√","=",
    };
    String[] rightSymbols={"÷","x","-","+","="};
    String[] topSymbols={"AC","+/-","%"};

    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel=new JLabel();
    JPanel displayPanel=new JPanel();
    JPanel buttonsPanel=new JPanel();

   Calculators(){
    frame.setVisible(true);
    frame.setSize(boardWith,boardHeight);
    frame.setLocationRelativeTo(null);
    frame.setResizable(false);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLayout(new BorderLayout());

    displayLabel.setBackground(customBlack);
    displayLabel.setForeground(Color.white);
    displayLabel.setFont(new Font("Arial",Font.PLAIN,60));
    displayLabel.setHorizontalAlignment(JLabel.RIGHT);
    displayLabel.setText("0");
    displayLabel.setOpaque(true);

    displayPanel.setLayout(new BorderLayout());
    displayPanel.add(displayLabel);
    frame.add(displayPanel,BorderLayout.NORTH);

    buttonsPanel.setLayout(new GridLayout(5,4));
    buttonsPanel.setBackground(customBlack);
    frame.add(buttonsPanel);

    for (int i = 0; i < buttonValues.length; i++) {
     JButton button = new JButton();
     String buttonValue = buttonValues[i];
     button.setFont(new Font("Arial",Font.PLAIN,20));
     button.setText(buttonValue);
     button.setFocusable(true);
     button.setBorder(new LineBorder(customDarkGray));
     buttonsPanel.add(button);

     if (Arrays.asList(topSymbols).contains(buttonValue)){
      button.setBackground(customLightGray);
      button.setForeground(customBlack);

     }else if (Arrays.asList(rightSymbols).contains(buttonValue)){
      button.setBackground(customOrange);
      button.setForeground(Color.white);

     }
     else {
      button.setBackground(customDarkGray);
      button.setForeground(Color.white);
     }


     button.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
       JButton button=(JButton) e.getSource();
       String buttonValue= button.getText();
      }
     });

    }
   }
}

