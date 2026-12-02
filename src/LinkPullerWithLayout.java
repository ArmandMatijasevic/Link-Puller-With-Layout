import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class LinkPullerWithLayout {
    private JFrame mainFrame;
    private JPanel controlPanel;
    private JTextField ia; //text input field
    private JTextArea oa; //text output area
    private int WIDTH = 800;
    private int HEIGHT = 700;
    private JLabel inputLabel;
//

    public LinkPullerWithLayout() {
        prepareGUI();
        Scanner scanner = new Scanner(System.in);
        try {
            boolean rerun = true;
            while (rerun == true) {//the first time rerun is true, then it is only true if the user enters 'r' at the end
                System.out.print("Enter your desired link: "); // lets user chose link
                String chosenURL = scanner.nextLine();//captures the input directly into a String variable
                System.out.print("Enter the filter for the links here (what you want each link printed to contain): "); //let user choose the string that filters the links
                String chosenFilter = scanner.nextLine();
                URL fred = new URL(chosenURL); //uses the user inputted URL
                URLConnection urlc = fred.openConnection();
                urlc.setRequestProperty("User-Agent", "Mozilla 5.0 (Windows; U; " + "Windows NT 5.1; en-US; rv:1.8.0.11) ");
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(urlc.getInputStream()));
                String line;


                while ((line = reader.readLine()) != null) {
                    int start = 0; //The start starts at 0
                    while ((start = line.indexOf("https://", start)) != -1) { //finds all URLs starting with 'https://'
                        String shortline = line.substring(start); //shortened line starts at https
                        int endDoubleQuote = shortline.indexOf("\""); //finds the next double quote in the line
                        int endSingleQuote = shortline.indexOf("'"); //finds the next single quote in the line
                        int end;
                        if (endDoubleQuote == -1) {
                            end = endSingleQuote; //if there is no double quote use single quote as the end
                        } else if (endSingleQuote == -1) {
                            end = endDoubleQuote; //if there is no single quote use double quote as the end
                        } else {
                            end = Math.min(endDoubleQuote, endSingleQuote); //if both single and double quotes are present, use the one that occurs first after the start of the quote
                        }
                        if (end != 0) {
                            String singleURL = shortline.substring(0, end); //shortens shortline to just the URL
                            if (singleURL.contains(chosenFilter)) {
                                System.out.println(singleURL); //prints out only the URL, so long as end is not 0 and contains the user inputted filter
                                oa.append(singleURL);
                            }
                        }
                        start++; //adds +one to the start
                    }
                }
                rerun = false; //does not rerun the program until the user chooses to
                System.out.println("Enter 'r' to rerun the program, or enter 'art' to see some art!");
                String restart = scanner.nextLine();
                if (restart.equals("r")) {
                    System.out.println("restarting...");
                    rerun = true;
                } //if the user enters 'r' the process restarts
                else {
                    rerun = false; //if anything besides 'art' or 'r' is entered, it stops
                }
                reader.close();
            }


        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public static void main(String[] args) {
        LinkPullerWithLayout linkPullerWithLayout = new LinkPullerWithLayout();
    }

    private void prepareGUI() {
        mainFrame = new JFrame("Simple Application"); // makes box
        mainFrame.setSize(WIDTH, HEIGHT);
        mainFrame.setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        mainFrame.add(topPanel, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topPanel.add(inputPanel, BorderLayout.NORTH);
        inputLabel = new JLabel("Link:");
        inputPanel.add(inputLabel);
        ia = new JTextField(50);
        inputPanel.add(ia);

        controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        addButtons();
        topPanel.add(controlPanel, BorderLayout.CENTER);

        oa = new JTextArea();
        oa.setEditable(false);
        Font customFont = new Font("Arial", Font.BOLD, 18);
        oa.setFont(customFont);
        JScrollPane scrollPane = new JScrollPane(oa);
        mainFrame.add(scrollPane, BorderLayout.CENTER);

        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });
        mainFrame.setVisible(true);
    }

    private void addButtons() {
        JButton submitButton = new JButton("Submit");
        submitButton.setActionCommand("Submit");
        submitButton.addActionListener(new ButtonClickListener());
        controlPanel.add(submitButton);
        JButton resetButton = new JButton("Reset");
        resetButton.setActionCommand("Reset");
        resetButton.addActionListener(new ButtonClickListener());
        controlPanel.add(resetButton);
        JButton addLineBreakButton = new JButton("Add Line Break");
        addLineBreakButton.setActionCommand("AddLineBreak");
        addLineBreakButton.addActionListener(new ButtonClickListener());
        controlPanel.add(addLineBreakButton);

        mainFrame.setVisible(true);// always have to set mainframe visibility to true when changing something on it
    }

    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            try {
                boolean rerun = true;
                while (rerun == true) {//the first time rerun is true, then it is only true if the user enters 'r' at the end
                    // System.out.print("Enter your desired link: "); // lets user chose link
                    // String chosenURL = scanner.nextLine();//captures the input directly into a String variable
                    // System.out.print("Enter the filter for the links here (what you want each link printed to contain): "); //let user choose the string that filters the links
                    // String chosenFilter = scanner.nextLine();
                    URL fred = new URL("https://mail.google.com/mail/u/0/#inbox"); //uses the user inputted URL
                    URLConnection urlc = fred.openConnection();
                    urlc.setRequestProperty("User-Agent", "Mozilla 5.0 (Windows; U; " + "Windows NT 5.1; en-US; rv:1.8.0.11) ");
                    BufferedReader reader = new BufferedReader(
                            new InputStreamReader(urlc.getInputStream()));
                    String line;


                    while ((line = reader.readLine()) != null) {
                        int start = 0; //The start starts at 0
                        while ((start = line.indexOf("https://", start)) != -1) { //finds all URLs starting with 'https://'
                            String shortline = line.substring(start); //shortened line starts at https
                            int endDoubleQuote = shortline.indexOf("\""); //finds the next double quote in the line
                            int endSingleQuote = shortline.indexOf("'"); //finds the next single quote in the line
                            int end;
                            if (endDoubleQuote == -1) {
                                end = endSingleQuote; //if there is no double quote use single quote as the end
                            } else if (endSingleQuote == -1) {
                                end = endDoubleQuote; //if there is no single quote use double quote as the end
                            } else {
                                end = Math.min(endDoubleQuote, endSingleQuote); //if both single and double quotes are present, use the one that occurs first after the start of the quote
                            }
                            if (end != 0) {
                                String singleURL = shortline.substring(0, end); //shortens shortline to just the URL
                                if (singleURL.contains("a")) {
                                    System.out.println(singleURL); //prints out only the URL, so long as end is not 0 and contains the user inputted filter
                                }
                            }
                            start++; //adds +one to the start
                        }
                    }
                    rerun = false; //does not rerun the program until the user chooses to
                    // System.out.println("Enter 'r' to rerun the program, or enter 'art' to see some art!");
                    // String restart = scanner.nextLine();
                    // if (restart.equals("r")){
                    //     System.out.println("restarting...");
                    //     rerun = true;
                    // } //if the user enters 'r' the process restarts
                    // else  {
                    //     rerun = false; //if anything besides 'art' or 'r' is entered, it stops
                    // }
                     reader.close();
                }


            } catch (Exception ex) {
                System.out.println(ex);
            }

            int sumbits = 0;

            if(command.equals("Submit"))

            {
                inputLabel.setText("Must Include: ");
                sumbits++;
                oa.append("hi");
            }
            else if(command.equals("Reset"))

            {
                ia.setText("");
                oa.setText("");
                inputLabel.setText("Link: ");
            }
            else if(command.equals("AddLineBreak"))

            {
                oa.append("-------------------------------------------------------------------------------------------------------------------------------------------------\n");
            }
            if(sumbits >=2)

            {
                //run the link pulling

            }
        }


    }
}