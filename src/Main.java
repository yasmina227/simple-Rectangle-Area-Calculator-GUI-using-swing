import javax.swing.*; // to call UI tools like buttons and frames and x refer to extension
//import java.awt.*;    // call layout like colors,and fonts
//import java.awt.event.*;  // its resposible about event if user click button or press key  on keyboard
//
//public class RectangleCalculator{
//    public static void main(String[] args){
//        //============== create frame ====================
//        JFrame frame =new JFrame("Rectangle Area"); // create new frame with title Rectangle Area
//        frame.setSize(400,300); //set hte height and width of new farme in pixel
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // be sure tht the program will close totally when click exit
//        frame.setLayout(new GridLayout(5,2)); // make the window consist of two columns and five rows
//
//
//        //padding
//        ((JPanel)frame.getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
//
//
//
//        //============= create labels ====================
//
//
//         //reserve four places for four labels
//        //SwingConstants.RIGHT to make text to right in their place
//        JLabel lengthL = new JLabel("Enter the length: ", SwingConstants.LEFT);
//        JLabel widthL = new JLabel("Enter the width: ", SwingConstants.LEFT);
//        JLabel areaL = new JLabel("The area is: ", SwingConstants.LEFT);
//        JLabel perimeterL = new JLabel("Perimeter: ", SwingConstants.LEFT);
//
//        // reserve four boxes where user write variables each one take 10 columns
//        JTextField lengthTF = new JTextField(10);
//        JTextField widthTF = new JTextField(10);
//        JTextField areaTF = new JTextField(10);
//        areaTF.setEditable(false); // user can't edit it
//        JTextField perimeterTF = new JTextField(10);
//        perimeterTF.setEditable(false);// user can't edit it
//
//        // create two buttons
//        JButton calculateB = new JButton("Calculate");
//        JButton exitB = new JButton("Exit");
//
//        //actions
//        //ActionListener is ready to detect action
//
//        ActionListener calcAction = new ActionListener() {
//            @Override  // i write the actual job for the function writed in jave
//            public void actionPerformed(ActionEvent e) {  // actionPerformed is the function that will performed when an event occur
//                try {
//                      double length = Double.parseDouble(lengthTF.getText());
//                    double width = Double.parseDouble(widthTF.getText());
//                    double area = length * width;
//                    double perimeter = 2 * (length + width);
//                    areaTF.setText(String.valueOf(area));
//                    perimeterTF.setText(String.valueOf(perimeter));
//                }catch(NumberFormatException ex) {
//                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers!");
//                }
//            }
//
//        };
//        // add elements to frame
//        calculateB.addActionListener(calcAction);
//        lengthTF.addActionListener(calcAction);
//        widthTF.addActionListener(calcAction);
//
//        exitB.addActionListener(e -> System.exit(0));
//
//        frame.add(lengthL); frame.add(lengthTF);
//        frame.add(widthL); frame.add(widthTF);
//        frame.add(areaL); frame.add(areaTF);
//        frame.add(perimeterL); frame.add(perimeterTF);
//        frame.add(calculateB); frame.add(exitB);
//
//         //make enter key refer to button calculateB by default
//        frame.getRootPane().setDefaultButton(calculateB);
//
//
//
//        frame.setVisible(true); // make all of this apear on screen
//
//    }
//}