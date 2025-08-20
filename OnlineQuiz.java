import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class OnlineQuiz extends JFrame implements ActionListener {
    JLabel questionLabel;
    JRadioButton[] options = new JRadioButton[4];
    JButton nextButton, resultButton;
    ButtonGroup bg;
    int current = 0, correct = 0;
    
    // Sample questions and answers
    String questions[][] = {
            {"Which language is platform independent?", "C", "C++", "Java", "Python", "Java"},
            {"Which one is not an OOP concept?", "Inheritance", "Encapsulation", "Polymorphism", "Compilation", "Compilation"},
            {"Which is the fastest memory?", "Cache", "Hard Disk", "RAM", "Registers", "Registers"},
            {"What is the default value of int in Java?", "0", "1", "null", "Not defined", "0"},
            {"Which keyword is used for inheritance in Java?", "this", "super", "extends", "implements", "extends"}
    };

    public OnlineQuiz() {
        setTitle("Online Quiz Application");
        setSize(600, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(230, 240, 250));

        // Question Label
        questionLabel = new JLabel();
        questionLabel.setBounds(50, 40, 500, 30);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(questionLabel);

        // Options
        bg = new ButtonGroup();
        for (int i = 0; i < 4; i++) {
            options[i] = new JRadioButton();
            options[i].setBounds(100, 100 + (30 * i), 300, 25);
            options[i].setBackground(new Color(230, 240, 250));
            bg.add(options[i]);
            add(options[i]);
        }

        // Buttons
        nextButton = new JButton("Next");
        resultButton = new JButton("Result");
        nextButton.setBounds(150, 250, 100, 30);
        resultButton.setBounds(300, 250, 100, 30);
        resultButton.setEnabled(false);

        add(nextButton);
        add(resultButton);

        nextButton.addActionListener(this);
        resultButton.addActionListener(this);

        setQuestion();

        setVisible(true);
    }

    // Display current question
    void setQuestion() {
        bg.clearSelection();
        questionLabel.setText("Q" + (current + 1) + ": " + questions[current][0]);
        for (int i = 0; i < 4; i++) {
            options[i].setText(questions[current][i + 1]);
        }
    }

    // Check answer
    boolean checkAnswer() {
        String selected = "";
        for (JRadioButton rb : options) {
            if (rb.isSelected()) {
                selected = rb.getText();
            }
        }
        return selected.equals(questions[current][5]);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextButton) {
            if (checkAnswer()) correct++;
            current++;
            if (current < questions.length) {
                setQuestion();
                if (current == questions.length - 1) {
                    nextButton.setEnabled(false);
                    resultButton.setEnabled(true);
                }
            }
        }
        if (e.getSource() == resultButton) {
            if (checkAnswer()) correct++;
            JOptionPane.showMessageDialog(this, "Your Score: " + correct + "/" + questions.length);
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new OnlineQuiz();
    }
}
