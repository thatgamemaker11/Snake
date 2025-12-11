import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class calc { // decalres varibles
    String Result = "";
    String FirstNUM="";
    String SecondNUM="";
    String opp = "";
    public calc(){


        // A JFrame is a window where we can design our UI
        JFrame frame = new JFrame("My app");
        frame.setSize(500, 500);
        frame.setLayout(null);

        // create a Button and a Label
        JLabel resultLabel = new JLabel();
        JButton Button1 = new JButton("1"); // definines all buttons
        JButton Button2 = new JButton("2");
        JButton Button3 = new JButton("3");
        JButton Button4 = new JButton("4");
        JButton Button5 = new JButton("5");
        JButton Button6 = new JButton("6");
        JButton Button7 = new JButton("7");
        JButton Button8 = new JButton("8");
        JButton Button9 = new JButton("9");
        JButton Button0 = new JButton("0");
        JButton ButtonDEC = new JButton(".");

        JButton ButtonAdd = new JButton("+");
        JButton ButtonSub = new JButton("-");
        JButton ButtonMul = new JButton("X");
        JButton ButtonDiv = new JButton("/");

        JButton ButtonEKK = new JButton("=");

        JButton ButtonCLR = new JButton("CLEAR");
        JButton ButtonNEG = new JButton("+/-");

        // place and size for components
        // setBounds(x position, y position, width, height)
        Button1.setBounds(100, 100, 50, 50); // defines all buttons
        Button2.setBounds(150, 100, 50, 50);
        Button3.setBounds(200, 100, 50, 50);
        Button4.setBounds(100, 150, 50, 50);
        Button5.setBounds(150, 150, 50, 50);
        Button6.setBounds(200, 150, 50, 50);
        Button7.setBounds(100, 200, 50, 50);
        Button8.setBounds(150, 200, 50, 50);
        Button9.setBounds(200, 200, 50, 50);
        Button0.setBounds(150, 250, 50, 50);
        ButtonDEC.setBounds(200, 250, 50, 50);

        ButtonAdd.setBounds(300, 100, 50, 50);
        ButtonSub.setBounds(300, 150, 50, 50);
        ButtonMul.setBounds(300, 200, 50, 50);
        ButtonDiv.setBounds(300, 250, 50, 50);

        ButtonEKK.setBounds(350, 100, 50, 200);
        ButtonCLR.setBounds(100, 300, 300, 50);
        ButtonNEG.setBounds(100, 250, 50, 50);


        resultLabel.setBounds(100,50,500,50);
        resultLabel.setFont(new Font("Arial",Font.PLAIN, 32)); // creates label
        resultLabel.setForeground(Color.ORANGE);

        // add components to JFrame f
        frame.add(Button1);
        frame.add(Button2); // adds numbers
        frame.add(Button3);
        frame.add(Button4);
        frame.add(Button5);
        frame.add(Button6);
        frame.add(Button7);
        frame.add(Button8);
        frame.add(Button9);
        frame.add(Button0);
        frame.add(ButtonDEC);

        frame.add(ButtonAdd); // add operators
        frame.add(ButtonDiv);
        frame.add(ButtonMul);
        frame.add(ButtonSub);

        frame.add(ButtonEKK);
        frame.add(ButtonCLR);
        frame.add(ButtonNEG);

        frame.add(resultLabel); // ad label

        // add event listener for button click

        Button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Result = Result+1;
                resultLabel.setText(Result);
            }    }); // adds buttons
        Button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Result = Result+2;
                resultLabel.setText(Result);
            }    });
        Button3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Result = Result+3;
                resultLabel.setText(Result);
            }    });
        Button4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Result = Result+4;
                resultLabel.setText(Result);
            }    });
        Button5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Result = Result+5;
                resultLabel.setText(Result);
            }    });
        Button6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Result = Result+6;
                resultLabel.setText(Result);
            }    });
        Button7.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Result = Result+7;
                resultLabel.setText(Result);
            }    });
        Button8.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Result = Result+8;
                resultLabel.setText(Result);
            }    });
        Button9.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Result = Result+9;
                resultLabel.setText(Result);
            }    });
        Button0.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Result = Result+0;
                resultLabel.setText(Result);
            }    });
        ButtonDEC.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Result = Result+".";
                resultLabel.setText(Result);
            }    });
        ButtonNEG.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Result.charAt(0) == '-'){
                    Result = Result.substring(1);
                }
                else{
                    Result = "-"+Result;
                }
                resultLabel.setText(Result);
            }    });


        ButtonAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                FirstNUM = Result;
                opp = "+";
                Result = "";
                resultLabel.setText("+");
            }    }); // clears label and chooses operator
        ButtonSub.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                FirstNUM = Result;
                opp = "-";
                Result = "";
                resultLabel.setText("-");
            }    });//  |
        ButtonMul.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                FirstNUM = Result;
                opp = "X";
                Result = "";
                resultLabel.setText("X");
            }    });//  |
        ButtonDiv.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                FirstNUM = Result;
                opp = "/";
                Result = "";
                resultLabel.setText("/");
            }    });//  |
        ButtonCLR.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                FirstNUM = Result;
                opp = "";
                Result = "";
                FirstNUM = "";
                resultLabel.setText("");
            }    });//  ^

        ButtonEKK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (opp.equals("+")) {
                    double str = Double.parseDouble(FirstNUM)+Double.parseDouble(Result); // convert to double and does thr operation
                    resultLabel.setText(""+str);
                    Result = Double.toString(str);
                }
                else if (opp.equals("-")) {
                    double str = Double.parseDouble(FirstNUM)-Double.parseDouble(Result);
                    resultLabel.setText(""+str);
                    Result = Double.toString(str);
                }
                else if (opp.equals("X")) {
                    double str = Double.parseDouble(FirstNUM)*Double.parseDouble(Result);
                    resultLabel.setText(""+str);
                    Result = Double.toString(str);
                }
                else if (opp.equals("/")) {
                    if (Double.parseDouble(Result) == 0){ // checks is div by 0
                        resultLabel.setText("ERROR!!");
                        Result = "";
                    }
                    else {
                        double str = Double.parseDouble(FirstNUM) / Double.parseDouble(Result);
                        resultLabel.setText("" + str);
                        Result = Double.toString(str);
                    }
                }

            }    }); // euquals and adds numbers

        // make the frame visible
        frame.setVisible(true);
    }
    public void run(){

    }
}

