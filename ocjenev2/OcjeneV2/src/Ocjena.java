import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ocjena {
    private JButton izracunajButton;
    private JTextField textImeSt;
    private JTextField textPr1;
    private JTextField textPr2;
    private JTextField textZI;
    private JTextField TextUK;
    private JTextField textOcjena;
    private JTextField textUpit;
    private JPanel Main;

    public Ocjena()
    {
        izracunajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int m1,m2,m3;
                m1=Integer.parseInt(textPr1.getText());
                m2=Integer.parseInt(textPr2.getText());
                m3=Integer.parseInt(textZI.getText());

                int tot=m1+m2+m3;


                TextUK.setText(String.valueOf(tot));

                if(tot>55)
                {
                textUpit.setText("Polozen");
                }else {textUpit.setText("Nije polozen"); }
            }
        });

    }


    public static void main(String[] args) {
        JFrame frame = new JFrame("Ocjena");
        frame.setContentPane(new Ocjena().Main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);



    }
}
