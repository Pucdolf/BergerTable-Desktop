/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.hetnal.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.FocusTraversalPolicy;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author User
 */
public class GraphicalView extends JFrame implements View, ActionListener{

    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);
    
    //1/3
    private final JPanel stepCountPanel = new JPanel(new GridBagLayout());
    private final JSpinner teamCountSpinner = new JSpinner(new SpinnerNumberModel(4,2,64,1));
    private final JButton teamCountNextBtn = new JButton("Next");
    private CountDownLatch countChosenLatch;

    //2/3
    private final JPanel stepNamesPanel = new JPanel(new BorderLayout());
    private JTable namesTable;
    private DefaultTableModel namesModel;
    private final JButton namesBackBtn = new JButton("Back");
    private final JButton namesAcceptBtn = new JButton("Generate Schedule");
    private CountDownLatch namesAcceptedLatch;

    //3/3
    private final JPanel resultsPanel = new JPanel(new BorderLayout(12, 12));
    private JTable scheduleTable;
    private final JButton resultsCloseBtn = new JButton("Close");
    private final JLabel statusLabel = new JLabel("");
    
    public GraphicalView(){
        super("Round-Robin Schedule Generator");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setMinimumSize(new Dimension(760,560));
        this.setLocationByPlatform(true);
        this.getAccessibleContext()
                .setAccessibleDescription("Main window of the Round-Robin Schedule Generator.");
        
        buildStepCountPanel();
        buildStepNamesPanel();
        buildResultsPanel();
        
        root.setBorder(new EmptyBorder(12,12,12,12));
        root.add(stepCountPanel,"step-count");
        root.add(stepNamesPanel, "step-names");
        root.add(resultsPanel, "results");
        
        this.setContentPane(root);
        this.setVisible(true);
        
    }
    
    
    private void buildStepCountPanel(){
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6,6,6,6);  
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel title = new JLabel("Step 1/3 - Choose the number of teams: ");
        title.setFont(title.getFont().deriveFont(Font.BOLD,16f));
        title.getAccessibleContext()
                .setAccessibleDescription("Header for entering number of teams.");
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        stepCountPanel.add(title, gbc);
        
        JLabel countLabel = new JLabel("Number of teams:");
        countLabel.setDisplayedMnemonic(KeyEvent.VK_N);
        countLabel.setLabelFor(teamCountSpinner);
        countLabel.setToolTipText("Minimum 2, maximum 64.");
        countLabel.getAccessibleContext()
                .setAccessibleDescription("Label for the team count field.");
        teamCountSpinner.setToolTipText("Select the number of teams (2-64).");
        teamCountSpinner.getAccessibleContext()
                .setAccessibleDescription("Spinner to select the number of teams. Use arrows or type a number.");
        ((JSpinner.DefaultEditor)teamCountSpinner.getEditor())
                .getTextField().setColumns(6);
       
        
        gbc.gridy = 1; gbc.gridwidth = 1;
        stepCountPanel.add(countLabel, gbc);
        gbc.gridx = 1;
        stepCountPanel.add(teamCountSpinner, gbc);
        
        teamCountNextBtn.setMnemonic(KeyEvent.VK_X);
        teamCountNextBtn.setToolTipText("Go to the team names step (Alt + X)");
        teamCountNextBtn.getAccessibleContext()
                .setAccessibleDescription("Button tot proceed to the next step.");
        teamCountNextBtn.addActionListener(this);
        
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        stepCountPanel.add(teamCountNextBtn, gbc);
        
        stepCountPanel.setFocusTraversalPolicy(
                new FocusTraversalOnOrder(
                new Component[] {teamCountSpinner, teamCountNextBtn}
        ));
        stepCountPanel.setFocusTraversalPolicyProvider(true);
        
    }
            
    
    public void buildStepNamesPanel(){
        
        JLabel title = new JLabel("Step 2/3 - Enter the team names: ");
        title.setFont(title.getFont().deriveFont(Font.BOLD,16f));
        title.getAccessibleContext()
                .setAccessibleDescription("Header for entering team names.");
        
        
        namesModel = new DefaultTableModel(               
                new Object[]{"Team name"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return true; } 
        };
        namesTable = new JTable(namesModel);
        namesTable.setAutoResizeMode(JTable.AUTO_RESIZE_LAST_COLUMN);
        namesTable.setRowHeight(24);
        namesTable.setFillsViewportHeight(true);
        namesTable.setToolTipText("Editable table: type the team names. Use Tab to move between cells.");
        namesTable.getAccessibleContext()
                .setAccessibleDescription("Editable table for entering team names. One column, multiple rows.");
        
        JScrollPane scroll = new JScrollPane(namesTable);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setBorder(BorderFactory.createTitledBorder("Teams"));
        
        JPanel top = new JPanel(new BorderLayout());
        top.add(title, BorderLayout.NORTH);
        top.add(scroll, BorderLayout.CENTER);
        
        //DODAJ BUTTONS
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        namesBackBtn.setMnemonic(KeyEvent.VK_B);
        namesBackBtn.setToolTipText("Go back to team count step (Alt + B).");
        namesBackBtn.getAccessibleContext()
                .setAccessibleDescription("Button to return to previous step.");
        namesBackBtn.addActionListener(this);
        
        namesAcceptBtn.setMnemonic(KeyEvent.VK_G);
        namesAcceptBtn.setToolTipText("Generate the schedule (Alt + G).");
        namesAcceptBtn.getAccessibleContext()
                .setAccessibleDescription("Button to accept names and generate schedule.");
        namesAcceptBtn.addActionListener(this);
        
        buttons.add(namesBackBtn);
        buttons.add(namesAcceptBtn);
        
        stepNamesPanel.add(top,BorderLayout.CENTER);
        stepNamesPanel.add(buttons, BorderLayout.SOUTH);
        
        stepNamesPanel.setFocusTraversalPolicy(
                new FocusTraversalOnOrder(
                new Component[]{namesTable, namesBackBtn, namesAcceptBtn}
        ));
        
        stepNamesPanel.setFocusTraversalPolicyProvider(true);
       
    }
    
   
   private void buildResultsPanel() {
        JLabel title = new JLabel("Step 3/3 – Generated schedule:");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));

        scheduleTable = new JTable();
        scheduleTable.setFillsViewportHeight(true);
        scheduleTable.setRowHeight(24);
        scheduleTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        scheduleTable.setToolTipText("Scroll horizontally or vertically to view all matches.");
        scheduleTable.getAccessibleContext().setAccessibleDescription("Table displaying the round-robin schedule.");

        JScrollPane scroll = new JScrollPane(scheduleTable);
        scroll.setBorder(BorderFactory.createTitledBorder("Schedule (Rounds in columns)"));

        resultsCloseBtn.setMnemonic(KeyEvent.VK_C);
        resultsCloseBtn.setToolTipText("Close window (Alt+C).");
        resultsCloseBtn.getAccessibleContext().setAccessibleDescription("Button to close the application window.");
        resultsCloseBtn.addActionListener(this);

        JPanel south = new JPanel(new BorderLayout());
        statusLabel.setBorder(new EmptyBorder(4, 0, 0, 0));
        statusLabel.setText("Ready.");
        south.add(statusLabel, BorderLayout.WEST);
        south.add(resultsCloseBtn, BorderLayout.EAST);

        resultsPanel.add(title, BorderLayout.NORTH);
        resultsPanel.add(scroll, BorderLayout.CENTER);
        resultsPanel.add(south, BorderLayout.SOUTH);

        resultsPanel.setFocusTraversalPolicy(new FocusTraversalOnOrder(
                new Component[]{scheduleTable, resultsCloseBtn}
        ));
        resultsPanel.setFocusTraversalPolicyProvider(true);
    }
    
    
    @Override
    public void helloMessage(String message) {
        statusLabel.setText("Welcome!");
    }

    @Override
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void showError(String error) {
        JOptionPane.showMessageDialog(this, error, "Error", JOptionPane.ERROR_MESSAGE);
    }

    @Override
    public int askTeamsCount() {
        cards.show(root,"step-count");
        this.toFront();
        
        teamCountSpinner.requestFocusInWindow();
        countChosenLatch = new CountDownLatch(1);
        try{
            countChosenLatch.await();
        } catch(InterruptedException e){}
        
        return ((Number) teamCountSpinner.getValue()).intValue();
    }

    @Override
    public List<String> askTeamNames(int n) {
        prepareNamesRowsForCount(n);
        
        cards.show(root, "step-names");
        SwingUtilities.invokeLater(() -> {
            namesTable.requestFocusInWindow();
            if(namesTable.getRowCount()> 0) namesTable.editCellAt(0, 0);
        });
        
        namesAcceptedLatch = new CountDownLatch(1);
        try{
            namesAcceptedLatch.await();
        }catch(InterruptedException e){}

        List<String> result = new ArrayList<>();
        for(int i = 0; i < namesModel.getRowCount(); i++){
            Object v = namesModel.getValueAt(i, 0);
            result.add(v==null ? "" : v.toString().trim());
        }
        return result;
    }

    @Override
    public void printSchedule(List<List<String>> schedule) {
        int rounds = schedule.size();
        int maxMatches = 0;
        for (List<String> round : schedule) maxMatches = Math.max(maxMatches, round.size());

        String[] columns = new String[rounds];
        for (int r = 0; r < rounds; r++) columns[r] = "Round " + (r + 1);

        Object[][] tableData = new Object[maxMatches][rounds];
        for (int r = 0; r < rounds; r++) {
            List<String> round = schedule.get(r);
            for (int m = 0; m < maxMatches; m++) {
                tableData[m][r] = (m < round.size()) ? round.get(m) : "";
            }
        }

        scheduleTable.setModel(new DefaultTableModel(tableData, columns) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        for (int c = 0; c < rounds; c++) {
            scheduleTable.getColumnModel().getColumn(c).setPreferredWidth(180);
        }
        statusLabel.setText("Schedule generated (" + rounds + " rounds).");
        cards.show(root, "results");
        scheduleTable.requestFocusInWindow();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        Object src = e.getSource();
        
        if(src == teamCountNextBtn){
            int newCount = ((Number) teamCountSpinner.getValue()).intValue();
           
            prepareNamesRowsForCount(newCount);
           
            if(countChosenLatch != null && countChosenLatch.getCount() > 0){
                countChosenLatch.countDown();
            }
            cards.show(root, "step-names");
            namesTable.requestFocusInWindow();
            
        } else if (src == namesBackBtn){
            cards.show(root, "step-count");
            teamCountSpinner.requestFocusInWindow();
        } else if (src == namesAcceptBtn){

            if(namesAcceptedLatch != null && namesAcceptedLatch.getCount() > 0){
                for(int i =0; i < namesModel.getRowCount(); i++){
                    Object v = namesModel.getValueAt(i, 0);
                    if (v == null || v.toString().trim().isEmpty()){
                        showError("Team name in row " + (i + 1) + " cannot be empty.");
                        namesTable.requestFocusInWindow();
                        namesTable.changeSelection(i,0,false,false);
                        return;
                    }
                }
                namesAcceptedLatch.countDown();
            }
            cards.show(root, "results");
        } else if(src == resultsCloseBtn){
            this.dispose();
        }
    }
    
    private void prepareNamesRowsForCount(int n){
        List<String> prev = new ArrayList<>();
        int old = namesModel.getRowCount();
        for(int i = 0; i < old; i++){
            Object v = namesModel.getValueAt(i, 0);
            prev.add(v == null ? "" : v.toString());
        }
        namesModel.setRowCount(0);
        for(int i = 0; i < n; i++){
            String val = (i<prev.size() && !prev.get(i).isBlank())
                    ? prev.get(i) : "Team " + (i + 1);
            namesModel.addRow(new Object[]{val});
        }
        
    }
    
    private static class FocusTraversalOnOrder extends FocusTraversalPolicy{

        private final Component[] order;
        
        FocusTraversalOnOrder(Component[] order){
            this.order = order;
        }
        
        @Override
        public Component getComponentAfter(Container aContainer, Component aComponent) {
            for(int i = 0; i < order.length; i++) if(order[i] == aComponent) return order[(i + 1 + order.length) % order.length];
            return order[0];
        }

        @Override
        public Component getComponentBefore(Container aContainer, Component aComponent) {
            for(int i = 0; i < order.length; i++) if(order[i] == aComponent) return order[(i - 1 + order.length) % order.length];
            return order[0];
        }

        @Override
        public Component getFirstComponent(Container aContainer) {
            return order[0];
        }

        @Override
        public Component getLastComponent(Container aContainer) {
            return order[order.length - 1];
        }

        @Override
        public Component getDefaultComponent(Container aContainer) {
            return order[0];
        }
        
    }
    
}
