import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RectangleCalculator{
    public static void main(String[] args){
        //============== create frame ====================
        JFrame frame =new JFrame("Rectangle Area");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(5,2));





        //============= create labels ====================



        JLabel lengthL = new JLabel("Enter the length: ", SwingConstants.LEFT);
        JLabel widthL = new JLabel("Enter the width: ", SwingConstants.LEFT);
        JLabel areaL = new JLabel("The area is: ", SwingConstants.LEFT);
        JLabel perimeterL = new JLabel("Perimeter: ", SwingConstants.LEFT);


        //create text field
        JTextField lengthTF = new JTextField(10);
        JTextField widthTF = new JTextField(10);
        JTextField areaTF = new JTextField(10);
        areaTF.setEditable(false); // user can't edit it
        JTextField perimeterTF = new JTextField(10);
        perimeterTF.setEditable(false);// user can't edit it

        // create two buttons
        JButton calculateB = new JButton("Calculate");
        JButton exitB = new JButton("Exit");

        //actions

        ActionListener calcAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                      double length = Double.parseDouble(lengthTF.getText());
                    double width = Double.parseDouble(widthTF.getText());
                    double area = length * width;
                    double perimeter = 2 * (length + width);
                    areaTF.setText(String.valueOf(area));
                    perimeterTF.setText(String.valueOf(perimeter));
                }catch(NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers!");
                }
            }

        };
        // add elements to frame
        calculateB.addActionListener(calcAction);
        lengthTF.addActionListener(calcAction);
        widthTF.addActionListener(calcAction);

        exitB.addActionListener(e -> System.exit(0));

        frame.add(lengthL); frame.add(lengthTF);
        frame.add(widthL); frame.add(widthTF);
        frame.add(areaL); frame.add(areaTF);
        frame.add(perimeterL); frame.add(perimeterTF);
        frame.add(calculateB); frame.add(exitB);

         //enter default
        frame.getRootPane().setDefaultButton(calculateB);



        frame.setVisible(true);

    }
}