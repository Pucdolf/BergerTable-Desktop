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
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;

/**
 *
 * @author User
 */
public class GraphicalView extends JFrame implements View, ActionListener{

    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);
    
    //1/3
    private final JPanel stepCountPanel = new JPanel();
    private final JSpinner teamCountSpinner = new JSpinner();
    private final JButton teamCountNextBtn = new JButton("Next");
    //2/3
    
    //3/3
    
    public GraphicalView(){
        super("Round-Robin Schedule Generator");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setMinimumSize(new Dimension(760,560));
        this.setLocationByPlatform(true);
        this.getAccessibleContext()
                .setAccessibleDescription("Main widnow of the Round-Robin Schedule Generator.");
        
        buildStepCountPanel();
        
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
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        stepCountPanel.add(title, gbc);
        
        JLabel countLabel = new JLabel("Number of teams:");
        countLabel.setDisplayedMnemonic(KeyEvent.VK_N);
        countLabel.setLabelFor(teamCountSpinner);
        countLabel.setToolTipText("Minimum 2, maximum 64");
        countLabel.getAccessibleContext()
                .setAccessibleDescription("Spinner to select the number of teams. Use arrows or type a number.");
        
        
        gbc.gridy = 1; gbc.gridwidth = 1;
        stepCountPanel.add(countLabel, gbc);
        gbc.gridx = 1;
        stepCountPanel.add(teamCountSpinner, gbc);
        
        teamCountNextBtn.setMnemonic(KeyEvent.VK_N);
        teamCountNextBtn.setToolTipText("Go to th team names step (Alt + N)");
        teamCountNextBtn.getAccessibleContext()
                .setAccessibleDescription("Button tot proceed to the next step.");
        teamCountNextBtn.addActionListener(this);
        
        
        stepCountPanel.add(teamCountNextBtn, gbc);
        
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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    private static class FocusTraversalOnOrder extends FocusTraversalPolicy{

        @Override
        public Component getComponentAfter(Container aContainer, Component aComponent) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public Component getComponentBefore(Container aContainer, Component aComponent) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public Component getFirstComponent(Container aContainer) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public Component getLastComponent(Container aContainer) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public Component getDefaultComponent(Container aContainer) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
        
    }
    
}
