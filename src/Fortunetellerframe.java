import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Random;

    public class Fortunetellerframe extends JFrame {

        JPanel mainPnl, titlePnl, displayPnl, cmdPnl;
        JLabel titleLbl;
        ImageIcon icon;
        JScrollPane scroller;
        JTextArea fortuneTA;
        JButton fortuneBtn, quitBtn;
        String fortunes[] = new String[15];

        int curFortuneDex = -1;

        public Fortunetellerframe() {

            loadFortunes();
            mainPnl = new JPanel();
            mainPnl.setLayout(new BorderLayout());
            add(mainPnl);
            createTitlePanel();
            createDisplayPanel();
            createControlPanel();
            setTitle("Fortune Teller");
            setSize(400, 400);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setVisible(true);
        }

        private void loadFortunes() {
            fortunes[0] = "You will have a great day!";
            fortunes[1] = "A surprise is waiting for you.";
            fortunes[2] = "You will meet someone special soon.";
            fortunes[3] = "Your hard work will pay off.";
            fortunes[4] = "An exciting opportunity is on the horizon.";
            fortunes[5] = "You will find happiness in unexpected places.";
            fortunes[6] = "A new adventure awaits you.";
            fortunes[7] = "You will achieve your goals.";
            fortunes[8] = "Good news is coming your way.";
            fortunes[9] = "You will make a valuable connection.";
            fortunes[10] = "Your creativity will shine.";
            fortunes[11] = "You will overcome a challenge successfully.";
            fortunes[12] = "A positive change is coming soon.";
            fortunes[13] = "You will discover a hidden talent.";
            fortunes[14] = "Your kindness will be rewarded.";
        }

        private void createTitlePanel() {
            titlePnl = new JPanel();
            icon = new ImageIcon("src/FortuneTeller.jpg");
            titleLbl = new JLabel(icon);
            titleLbl.setText("Welcome to the Fortune Teller!");
            titleLbl.setHorizontalTextPosition(JLabel.CENTER);
            titleLbl.setVerticalTextPosition(JLabel.BOTTOM);

            titlePnl.add(titleLbl);
            mainPnl.add(titlePnl, BorderLayout.NORTH);
        }

        private void createDisplayPanel() {
            displayPnl = new JPanel();
            fortuneTA = new JTextArea(10, 30);
            scroller = new JScrollPane(fortuneTA);
            displayPnl.add(new JScrollPane(fortuneTA));
            displayPnl.add(scroller);
            mainPnl.add(displayPnl, BorderLayout.CENTER);
        }

        private void createControlPanel() {
            Random rnd = new Random();
            cmdPnl = new JPanel();
            cmdPnl.setLayout(new GridLayout(1, 2));
            fortuneBtn = new JButton("Get Fortune");
            quitBtn = new JButton("Quit");
            quitBtn.addActionListener((ActionEvent ae) -> {
                int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
                if (response == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            });

            fortuneBtn.addActionListener((ActionEvent ae) -> {
                int newDex;
                do {
                    newDex = rnd.nextInt(fortunes.length);
                } while (newDex == curFortuneDex);
                curFortuneDex = newDex;
                fortuneTA.append(fortunes[newDex] + "\n");
            });

            cmdPnl.add(fortuneBtn);
            cmdPnl.add(quitBtn);
            mainPnl.add(cmdPnl, BorderLayout.SOUTH);

        }
    }