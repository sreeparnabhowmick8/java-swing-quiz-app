import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

class QuestionSeries {
    static String info = "Java Online Test Week  \n \nINSTRUCTIONS:\nThere are 25 questions in this test and 25 minutes to complete them all.\nThe finish button is highlighted in green when you reach the end of the test. \nClicking the finish button will display the results with the correct answers marked in light red.  \n \nThe time counter begins when you click on the 'Start Test' button \n \nBest of luck!\n";

    static String[] question = {
            "Question 1:\nWhat is the result of attempting to compile and run the following program?\n\npublic class JavaAppclass{\npublic static void main(String args){\n   String myString = \"javaprograms\";\n   System.out.println(myString);\n   }\n}\n",
            "Question 2:\nWhat is the result of attempting to compile and run the following program with \n\n>javac JavaApp.java\n>java JavaApp\n\nclass TryFirst{\n   String myString = \"javatest\";\n}\n\nclass JavaApp{\n\npublic static void main(String[] arg){\n System.out.println(new TryFirst().myString);\n}\n}\n",
            "Question 3: \nWhat is the result of attempting to compile and run the following program with \n>javac JavaApp.java\n>java JavaApp\n\nclass MyJavaApp{ \n   String myString = \"elephants\"; \npublic static void main(String[] arg){ \n      System.out.println(myString); \n   } \n}\n",
            "Question 4:\nWhat is the result?\n\nclass JavaApp{ \n  public static void main(String[] a){ \n    String textstr = \"hello\";\n    for (int i=4; i<5; i++)\n      System.out.println(str); \n  } \n}\n",
            "Question 5:\nWhat is the result here?\n\nclass MyJavaApp{ \n  public static void main(String[] a){ \n    int j=0;\n    for (int i=0; i<3; i++) j=j+i;\n      System.out.println(j); \n  } \n}\n",
            "Question 6:\nWhat is the result?\n\nclass MyJavaApp{ \n  public static void main(String[] a){ \n    int num1;\n    int num2 = 7;\n    num2= num1 * 2 +3;\n    System.out.println(num2); \n  } \n}\n",
            "Question 7:\nWhat is the result?\n\nclass MyJavaApp{ \n  int num1;\n  public static void main(String[] a){ \n    number1=2;\n    int number2 = 7;\n    number2= number1 * 2 +3;\n    System.out.println(number2); \n  } \n}\n",
            "Question 8:\nWhat is the result?\n\nclass JavaApp{ \n  static int number1 = 4;\n  public static void main(String[] a){ \n    number1=2;\n    int number2 = 7;\n    number2= number1 * 2 +3;\n    System.out.println(number2); \n  } \n}\n",
            "Question 9:\nWhat is the result?\n\nclass JavaApp{ \n  static int number1 = 3;\n  public static void main(String[] arg)\n    int number2 = 7;\n    number2= number2 + number1 * 2 +3;\n    System.out.println(number2); \n  } \n}\n",
            "Question 10:\nWhat is the result of compiling and running the following code?\n\nclass JavaApp{ \n  public static void main(String[] a){\n    int x = (int) (Math.random());\n    System.out.println(x); \n  } \n}\n",
            "Question 11:\nWhat is the result?\n\nclass Tryclass{ \n  static String text = \"rabbit\";\n  public static void main(String[] a){\n    int num = text.length;\n    System.out.println(num); \n  } \n}\n",
            "Question 12:\nWhat would be the result here?\n\nclass Myclass{ \n  public static void main(String[] a){\n    char []rabbit={'a','b','c','d'};\n    int num = rabbit.length;\n    System.out.println(num); \n  } \n}\n",
            "Question 13:\nWhat is the result here?\n\nclass JavaApp{ \n  public static void main(String[] a){\n    int number = 10;\n    String mystr = Integer.toBinaryString(number);\n    System.out.println(mystr); \n  } \n}\n",
            "Question 14:\nWhat would be the result if we were to run this program with\n>java MyJavaApp hello java world ?\n\nclass MyJavaApp{ \npublic static void main(String[] args){\n    System.out.println(args[1]); \n  } \n}\n",
            "Question 15:\nWhat is the result of this program?\n\nclass MyJavaApp{ \n  public static void main(String[] a){\n    double d =1.75;\n    int i = d;\n    System.out.println(i++); \n  } \n}\n",
            "Question 16:\nWhat is the result of this program?\n\nclass MyJavaApp{ \n  public static void main(String[] a){\n    int 1stNum = 5;\n    int 2ndNum = 3;\n    double d =1.25 +1stNum/2ndNum;\n    System.out.println(d); \n  } \n}\n",
            "Question 17:\nWhat is the result of this program?\n\nclass MyJavaApp{ \n public static void main(String[] arg){\n    int Num1 = 5;\n    int Num2 = 4;\n    double d =1.25 +Num1/Num2;\n    System.out.println(d); \n  } \n}\n",
            "Question 18:\nWhat is the result of this program?\n\nclass TryJavaApp{ \n  static float f;\n  public static void main(String[] ar){\n    int Number = 5;\n    f = 1.25;    \n    System.out.println(f*4); \n  } \n}\n",
            "Question 19:\nWhat is the result of this program?\n\nclass JavaApp{ \n  static float f;\n  public static void main(String[] ar){\n    int Num = 2;\n    f = (float)1.25 * 2;    \n    System.out.println(f * Num); \n  } \n}\n",
            "Question 20:\nWhat is the result of this program?\n\nclass HelloJavaApp{ \n public static void main(String[] ar){\n    byte num = 64;\n    num += num;\n    System.out.println(num); \n  } \n}\n",
            "Question 21:\nWhat is the result of this program?\n\nclass JavaApp{ \n  public static void main(String[] a){\n  double d = 1.56789;\n    long num = Math.round(d);\n    System.out.println(num); \n  } \n}\n",
            "Question 22:\nWhat is the result of this program?\n\nclass JavaApp{ \n  public static void main(String[] a){\n    double d = 1.56789;\n    int num = (int)Math.round(d * d);\n    System.out.println(num); \n  } \n}\n",
            "Question 23:\nWhat is the result of this program?\n\nclass MyJavaApp{\npublic static void main(String[] arg){\n    double doub1 = 1.51;\n    int number1 = (int) (doub1 +0.5);\n    System.out.println(number1); \n    double doub2 = -1.51;\n    int number2 = (int) (doub2 +0.5);\n    System.out.println(number2); \n  } \n}\n",
            "Question 24:\nWhat is the result of this program?\n\nclass TryApp{ \npublic static void main(String[] arg){\n    int num = 4;\n    num = (num + 4/2) % num+1;\n    System.out.println(num); \n  } \n}\n",
            "Question 25:\nWhat is the result?\n\nclass MyApp{ \n  public static void main(String[] ar){\n    for(int i=0; i<3; i++)\n      for(int j=1; j<3; j++)\n        System.out.print(j+i+\",\"); \n  } \n}\n"
    };

    static String[][] answers = {
            {"It will not compile as the main method String is not an array\n", "It will compile but there will be a runtime error if we try to run it with:- \n>java JavaApp\n", "The program is fine, but we will need another program to run it and get the output.\n", "It will compile and run and output \"java\" to the screen\n"},
            {"It will not compile as you cannot have 2 java source files on the same page\n", " \nIt will output \"javatest", "It will not compile as the String myString is not-static and it is being accessed from a static method\n", " \nIt compiles but there is no output at runtime\n"},
            {" \nFine - it will output elephants\n", "Runtime error MyJavaApp is not public\n", "Compiler error myString is a non-static variable being accessed in a static method\n", "Compile error in the main() method\n"},
            {" \nIt will output hello\n", "The out put will be  \nhello\nhello\n", " \nNo output the for loop needs a ' ; ' at the end\n", " \nCompilation error for loops have to start with a zero\n"},
            {" \n3\n", " \n6\n", " \n4\n", " \n2\n"},
            {" \n17\n", " \n5\n", " \n3\n", "It won't compile\n"},
            {" \n14\n", " \n7\n", " \n17\n", " \nError.\n"},
            {" \n16\n", " \n14\n", " \n7\n", " \nError\n"},
            {" \n15\n", " \n23\n", " \n50\n", " \nError\n"},
            {" \n1\n", " \nYou cannot predict the random result\n", " \n0\n", " \nError\n"},
            {" \n6\n", " \n5\n", " \n0\n", " \nError\n"},
            {" \n4\n", " \n3\n", " \n0\n", " \nError\n"},
            {" \n00001010\n", " \n10\n", " \n1010\n", " \nError\n"},
            {"hello java world\n", " \nhello\n", " \njava\n", " \nworld\n"},
            {" \n1.75\n", " \n2\n", " \n3\n", " \nError\n"},
            {" \n3.25\n", " \n2.25\n", " \n2.2... and a very long number\n", " \nThe code will not compile\n"},
            {" \n2.5\n", " \n2.25\n", " \n2.2 ... -something and a very long number\n", " \nThe code will not compile\n"},
            {" \nError float f is not initialised\n", " \noutput: 5\n", " \noutput: 5.0\n", " \nError, this is not a valid way to initialise a float type variable\n"},
            {" \n4.0\n", " \n5\n", " \n5.0\n", " \nError, it will not compile\n"},
            {" \n128\n", " \n-128\n", " \n1\n", " \nError, number is out of range\n"},
            {" \n1\n", " \n2\n", " \n1.0\n", " \nError\n"},
            {"3. - and to 15 decimal places\n", " \n2\n", " \n3\n", " \nError\n"},
            {" 2 \n-2\n", " 1\n-2\n", " 2\n-1\n", " 1\n-1\n"},
            {" \n1\n", " \n3\n", " \n4\n", " \n6\n"},
            {"1,2,2,3,3,4\n", "1,2,3,3,4,6\n", "1,2,3,4\n", " \n0,1,1,2,2,3,3,4\n"}
    };

    static int[] n = {2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
    static String[] choice = {"23", "2", "3", "1", "1", "4", "4", "3", "4", "3", "4", "1", "3", "3", "4", "4", "2", "4", "3", "2", "2", "3", "3", "2", "1"};
    static int tally = choice.length;
    static String testtitle = "Java Programming Online Test";
    static int timeLimit = 25;
    static int passMark = 15;
}

public class new_test extends JFrame {
    static String studentname = "";
    static int TOTAL = 0;

    static {
        try {
            TOTAL = QuestionSeries.tally;
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            studentname = JOptionPane.showInputDialog("Enter your name: ");
            if (studentname == null || studentname.trim().isEmpty()) {
                studentname = "Anonymous";
            } else {
                studentname = studentname.trim();
            }
        } catch (Exception e) {
            System.exit(0);
        }
    }

    int seconds = 0, minutes = 0;
    int quesnum = 0, itemCheck = 0, mark = 0;
    String[] answers = new String[TOTAL];

    JTextArea[] answerboxes = new JTextArea[4];
    JCheckBox[] boxes = new JCheckBox[4];
    JTextPane questionPane = new JTextPane();

    JLabel lblStudent, lblMessage, lblTimeCounter, lblTestResult, lblChoose;
    JButton btnStart, btnPrev, btnNext, btnFinish;

    boolean start_test = false, check_answer = false, finishtest = false;

    public new_test() {
        for (int i = 0; i < TOTAL; i++) {
            answers[i] = "";
        }

        setTitle(QuestionSeries.testtitle);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(850, 600));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        buildNorthPanel();
        buildCenterPanel();
        buildSouthPanel();
    }

    private void buildNorthPanel() {
        JPanel panelNorth = new JPanel(new BorderLayout());
        panelNorth.setBackground(new Color(230, 240, 255));
        panelNorth.setBorder(new EmptyBorder(10, 20, 10, 20));

        lblStudent = new JLabel("Welcome " + studentname + " to the Online Java Test");
        lblStudent.setFont(new Font("Arial", Font.BOLD, 18));

        lblTimeCounter = new JLabel("Questions: " + TOTAL);
        lblTimeCounter.setFont(new Font("Arial", Font.BOLD, 16));
        lblTimeCounter.setForeground(new Color(0, 100, 30));

        panelNorth.add(lblStudent, BorderLayout.WEST);
        panelNorth.add(lblTimeCounter, BorderLayout.EAST);

        add(panelNorth, BorderLayout.NORTH);
    }

    private void buildCenterPanel() {
        // Left Side - Question Area
        questionPane.setFont(new Font("Monospaced", Font.PLAIN, 14));
        questionPane.setText(QuestionSeries.info);
        questionPane.setEditable(false);
        questionPane.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollQuestion = new JScrollPane(questionPane);
        scrollQuestion.setBorder(BorderFactory.createTitledBorder("Question Area"));

        // Right Side - Options Area
        JPanel panelEast = new JPanel();
        panelEast.setLayout(new BoxLayout(panelEast, BoxLayout.Y_AXIS));
        panelEast.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Instructions/Messages at the top of right side
        JPanel infoPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        lblMessage = new JLabel("Ready to begin?");
        lblMessage.setForeground(Color.BLUE);
        lblChoose = new JLabel(" ");
        lblChoose.setFont(new Font("Arial", Font.BOLD, 12));

        if (QuestionSeries.timeLimit > 0) {
            lblTestResult = new JLabel("Time Limit: " + QuestionSeries.timeLimit + " minutes.");
        } else {
            lblTestResult = new JLabel("No time limit for this test.");
        }

        infoPanel.add(lblMessage);
        infoPanel.add(lblChoose);
        infoPanel.add(lblTestResult);
        infoPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        panelEast.add(infoPanel);
        panelEast.add(Box.createVerticalStrut(10));

        // Answer Options
        String[] boxLabels = {"A", "B", "C", "D"};
        ItemHandler itemHandler = new ItemHandler();

        for (int i = 0; i < 4; i++) {
            JPanel optionPanel = new JPanel(new BorderLayout(10, 0));
            optionPanel.setBorder(new EmptyBorder(5, 5, 5, 5));

            boxes[i] = new JCheckBox(boxLabels[i]);
            boxes[i].setFont(new Font("Arial", Font.BOLD, 14));
            boxes[i].addItemListener(itemHandler);
            boxes[i].setEnabled(false);

            answerboxes[i] = new JTextArea();
            answerboxes[i].setEditable(false);
            answerboxes[i].setLineWrap(true);
            answerboxes[i].setWrapStyleWord(true);
            answerboxes[i].setFont(new Font("Arial", Font.PLAIN, 13));
            answerboxes[i].setMargin(new Insets(5, 5, 5, 5));

            JScrollPane scrollAnswer = new JScrollPane(answerboxes[i]);
            scrollAnswer.setPreferredSize(new Dimension(300, 60));

            optionPanel.add(boxes[i], BorderLayout.WEST);
            optionPanel.add(scrollAnswer, BorderLayout.CENTER);
            panelEast.add(optionPanel);
        }

        // Split pane to separate question and answers cleanly
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollQuestion, panelEast);
        splitPane.setDividerLocation(400);
        splitPane.setResizeWeight(0.5);
        add(splitPane, BorderLayout.CENTER);
    }

    private void buildSouthPanel() {
        JPanel panelSouth = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelSouth.setBorder(BorderFactory.createEtchedBorder());

        btnStart = new JButton("Start Test");
        btnPrev = new JButton("Previous");
        btnNext = new JButton("Next");
        btnFinish = new JButton("Finish Test");

        btnPrev.setEnabled(false);
        btnNext.setEnabled(false);
        btnFinish.setEnabled(false);

        ActionHandler actionHandler = new ActionHandler();
        btnStart.addActionListener(actionHandler);
        btnPrev.addActionListener(actionHandler);
        btnNext.addActionListener(actionHandler);
        btnFinish.addActionListener(actionHandler);

        panelSouth.add(btnStart);
        panelSouth.add(btnPrev);
        panelSouth.add(btnNext);
        panelSouth.add(btnFinish);

        add(panelSouth, BorderLayout.SOUTH);
    }

    class ActionHandler implements ActionListener {
        public void actionPerformed(ActionEvent evt) {
            Object source = evt.getSource();

            if (source == btnStart) {
                btnStart.setVisible(false);
                btnPrev.setEnabled(true);
                btnNext.setEnabled(true);
                btnFinish.setEnabled(true);
                for (JCheckBox cb : boxes) cb.setEnabled(true);

                start_test = true;
                if (QuestionSeries.timeLimit > 0) {
                    new TimerThread();
                }
                displayquestion();
            }

            if (start_test && !check_answer) {
                if (source == btnPrev) {
                    recordanswer();
                    quesnum--;
                    if (quesnum < 0) quesnum = TOTAL - 1;
                    checkteststatus();
                    displayquestion();
                }

                if (source == btnNext) {
                    recordanswer();
                    quesnum++;
                    if (quesnum == TOTAL - 1) finishtest = true;
                    if (quesnum == TOTAL) quesnum = 0;
                    checkteststatus();
                    displayquestion();
                }

                if (source == btnFinish) {
                    if (finishtest || quesnum == TOTAL - 1) {
                        recordanswer();
                        quesnum = 0;

                        btnFinish.setBackground(Color.LIGHT_GRAY);
                        btnFinish.setEnabled(false);
                        lblTimeCounter.setForeground(Color.BLUE);

                        start_test = false;
                        check_answer = true;

                        for (JCheckBox cb : boxes) cb.setEnabled(false);

                        btnPrev.setText("Check Previous");
                        btnNext.setText("Check Next");

                        mark_ques();
                        displayquestion();
                        checkteststatus();
                        calculateResult();
                    } else {
                        JOptionPane.showMessageDialog(new_test.this,
                                "Cycle through all questions before pressing finish",
                                "Action Required", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            } else if (check_answer) {
                // Post-test review mode
                if (source == btnNext) {
                    quesnum++;
                    if (quesnum == TOTAL) quesnum = 0;
                    mark_ques();
                    displayquestion();
                    checkteststatus();
                }
                if (source == btnPrev) {
                    quesnum--;
                    if (quesnum < 0) quesnum = TOTAL - 1;
                    mark_ques();
                    displayquestion();
                    checkteststatus();
                }
            }
            validate();
        }
    }

    class TimerThread extends Thread {
        public TimerThread() {
            start();
        }
        public void run() {
            while (start_test) {
                try {
                    Thread.sleep(1000);
                    seconds++;
                    if (seconds % 60 == 0 && seconds != 0) {
                        seconds -= 60;
                        minutes++;
                    }
                    SwingUtilities.invokeLater(() -> {
                        lblTimeCounter.setText(String.format("Time: %02d:%02d", minutes, seconds));
                        if (minutes == QuestionSeries.timeLimit) {
                            start_test = false;
                            endTest();
                        }
                    });
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }

    public void checkteststatus() {
        if ((quesnum == TOTAL - 1) && (start_test)) {
            btnFinish.setBackground(new Color(150, 255, 150));
        } else {
            btnFinish.setBackground(UIManager.getColor("Button.background"));
        }

        // Restore checked options for this question
        if (answers[quesnum].length() > 0) {
            for (int i = 0; i < boxes.length; i++) {
                boxes[i].setSelected(false);
            }
            for (int i = 0; i < answers[quesnum].length(); i++) {
                int selectedBox = Integer.parseInt(answers[quesnum].substring(i, i + 1)) - 1;
                boxes[selectedBox].setSelected(true);
            }
        } else {
            for (JCheckBox box : boxes) {
                box.setSelected(false);
            }
        }
    }

    public void displayquestion() {
        int displayNum = quesnum + 1;
        questionPane.setText(QuestionSeries.question[quesnum]);
        questionPane.setCaretPosition(0); // Scroll to top

        if (start_test && !check_answer) {
            lblMessage.setText("Question " + displayNum + " of " + TOTAL);
        }

        for (int i = 0; i < 4; i++) {
            answerboxes[i].setText(QuestionSeries.answers[quesnum][i]);
        }

        if (start_test && !check_answer) {
            int allowedAnswers = QuestionSeries.n[quesnum];
            if (allowedAnswers == 1) lblChoose.setText("Choose ONE option");
            else if (allowedAnswers == 2) lblChoose.setText("Choose TWO options");
            else if (allowedAnswers == 3) lblChoose.setText("Choose THREE options");
            else lblChoose.setText("ALL are true");
        } else if (check_answer) {
            lblTimeCounter.setText("Review Mode");
            lblChoose.setText("Correct answers are highlighted.");
        }
    }

    public void recordanswer() {
        if (check_answer) return;
        StringBuilder tmp = new StringBuilder();
        for (int i = 0; i < boxes.length; i++) {
            if (boxes[i].isSelected()) {
                tmp.append(i + 1);
            }
        }
        answers[quesnum] = tmp.toString();
    }

    public void endTest() {
        lblMessage.setText("TIME OVER: please press 'Finish Test'");
        btnPrev.setEnabled(false);
        btnNext.setEnabled(false);
        btnFinish.setEnabled(true);
    }

    public void mark_ques() {
        for (JTextArea answerbox : answerboxes) {
            answerbox.setBackground(Color.WHITE);
        }
        String correctChoice = QuestionSeries.choice[quesnum];
        for (int i = 0; i < correctChoice.length(); i++) {
            int correctIndex = Integer.parseInt(correctChoice.substring(i, i + 1)) - 1;
            answerboxes[correctIndex].setBackground(new Color(255, 200, 200));
        }

        if (correctChoice.equals(answers[quesnum])) {
            lblMessage.setText("Answer correct, well done!");
            lblMessage.setForeground(new Color(0, 150, 0));
        } else {
            lblMessage.setText("Sorry, you got this one wrong.");
            lblMessage.setForeground(Color.RED);
        }
    }

    public void calculateResult() {
        mark = 0;
        for (int i = 0; i < TOTAL; i++) {
            if (QuestionSeries.choice[i].equals(answers[i])) {
                mark++;
            }
        }

        double percentage = ((double) mark / TOTAL) * 100;
        java.text.DecimalFormat df = new java.text.DecimalFormat("#0.0");

        if (percentage >= QuestionSeries.passMark) {
            lblTestResult.setText("Well done " + studentname + ", you passed!");
            lblTestResult.setForeground(new Color(0, 150, 0));
        } else {
            lblTestResult.setText("Better luck next time, " + studentname);
            lblTestResult.setForeground(Color.RED);
        }

        lblStudent.setText("Final score: " + mark + " / " + TOTAL + " (" + df.format(percentage) + "%)");

        new ResultWindow().setVisible(true);
    }

    class ResultWindow extends JFrame {
        ResultWindow() {
            super(studentname + " - Results");
            setSize(400, 500);
            setLocationRelativeTo(new_test.this);

            JPanel resultPanel = new JPanel();
            resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
            resultPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
            resultPanel.setBackground(Color.WHITE);

            JLabel lblHeader = new JLabel(String.format("Marks: %d/%d - Percentage: %d%%", mark, TOTAL, (mark * 100 / TOTAL)));
            lblHeader.setFont(new Font("Arial", Font.BOLD, 16));
            lblHeader.setAlignmentX(Component.CENTER_ALIGNMENT);
            resultPanel.add(lblHeader);
            resultPanel.add(Box.createVerticalStrut(20));

            for (int i = 0; i < TOTAL; i++) {
                boolean isCorrect = QuestionSeries.choice[i].equals(answers[i]);
                JLabel lblResult = new JLabel("Question " + (i + 1) + ": " + (isCorrect ? "Correct" : "Wrong"));
                lblResult.setForeground(isCorrect ? new Color(0, 120, 0) : Color.RED);
                lblResult.setFont(new Font("Arial", Font.PLAIN, 14));
                resultPanel.add(lblResult);
                resultPanel.add(Box.createVerticalStrut(5));
            }

            JScrollPane scrollPane = new JScrollPane(resultPanel);
            add(scrollPane);
        }
    }

    class ItemHandler implements ItemListener {
        public void itemStateChanged(ItemEvent evt) {
            if (start_test && !check_answer) {
                itemCheck = 0;
                for (JCheckBox box : boxes) {
                    if (box.isSelected()) itemCheck++;
                }

                if (itemCheck > QuestionSeries.n[quesnum]) {
                    Toolkit.getDefaultToolkit().beep();
                    String msg = "There is only " + QuestionSeries.n[quesnum] + " possible answer(s) for this question.";
                    JOptionPane.showMessageDialog(new_test.this, msg, "Information", JOptionPane.INFORMATION_MESSAGE);
                    // Revert the check
                    JCheckBox source = (JCheckBox) evt.getSource();
                    source.setSelected(false);
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new new_test().setVisible(true);
        });
    }
}
