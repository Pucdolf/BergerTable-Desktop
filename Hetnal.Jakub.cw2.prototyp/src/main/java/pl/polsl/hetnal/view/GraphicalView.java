/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.hetnal.view;

import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FocusTraversalPolicy;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;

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
    private final JPanel stepNamesPanel = new JPanel(new GridBagLayout());
    private JTable namesTable;
    private final JButton namesBackBtn = new JButton("Back");
    private final JButton namesAcceptBtn = new JButton("Generate Schedule");
    private CountDownLatch namesAcceptedLatch;

    //3/3
    
    public GraphicalView(){
        super("Round-Robin Schedule Generator");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setMinimumSize(new Dimension(760,560));
        this.setLocationByPlatform(true);
        this.getAccessibleContext()
                .setAccessibleDescription("Main widnow of the Round-Robin Schedule Generator.");
        
        buildStepCountPanel();
        
        root.setBorder(new EmptyBorder(12,12,12,12));
        root.add(stepCountPanel,"step-count");
        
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
        
        JLabel title = new JLabel("Step 2/3 - Enter the number of teams: ");
        title.setFont(title.getFont().deriveFont(Font.BOLD,16f));
        title.getAccessibleContext()
                .setAccessibleDescription("Header for entering team names.");
        
        
       
    }
    
    @Override
    public void helloMessage(String message) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void showMessage(String message) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void showError(String error) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void printSchedule(List<List<String>> schedule) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        Object src = e.getSource();
        
        if(src == teamCountNextBtn){
            int newCount = ((Number) teamCountSpinner.getValue()).intValue();
            System.out.println(newCount);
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
