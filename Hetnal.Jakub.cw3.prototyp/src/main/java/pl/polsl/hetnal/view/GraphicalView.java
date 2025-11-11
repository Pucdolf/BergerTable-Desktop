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
import lombok.*;


/**
 * Swing GUI implementation of View.
 *
 * A single JFrame window using CardLayout:
 * - Step 1: Choose number of teams (JSpinner).
 * - Step 2: Enter the team names (editable JTable inside JScrollPane).
 * - Step 3: Display the generated schedule (non-editable JTable).
 *
 * All controls include accessibility features:
 * tooltips, mnemonics, accessible descriptions,
 * logical Tab order, and visual error reporting (no console output).
 *
 * @author Jakub Hetnal
 * @version 1.0
 */
@Getter
@Setter
public class GraphicalView extends JFrame implements View, ActionListener {

    /** Manages switching between wizard-like steps. */
    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);

    // 1/3 - Step: Team count
    /** Panel for step 1 (selecting team count). */
    private final JPanel stepCountPanel = new JPanel(new GridBagLayout());
    /** Spinner to select number of teams. */
    private final JSpinner teamCountSpinner = new JSpinner(new SpinnerNumberModel(4, 2, 64, 1));
    /** Button to proceed from step 1 to step 2. */
    private final JButton teamCountNextBtn = new JButton("Next");
    /** Latch used by the controller to wait until the user confirms team count. */
    private CountDownLatch countChosenLatch;

    // 2/3 - Step: Team names
    /** Panel for step 2 (entering team names). */
    private final JPanel stepNamesPanel = new JPanel(new BorderLayout());
    /** Table component to edit team names. */
    private JTable namesTable;
    /** Data model backing the names table. */
    private DefaultTableModel namesModel;
    /** Button to go back to step 1. */
    private final JButton namesBackBtn = new JButton("Back");
    /** Button to accept names and request schedule generation. */
    private final JButton namesAcceptBtn = new JButton("Generate Schedule");
    /** Latch used by the controller to wait until the user confirms team names. */
    private CountDownLatch namesAcceptedLatch;

    // 3/3 - Step: Results
    /** Panel for step 3 (displaying the generated schedule). */
    private final JPanel resultsPanel = new JPanel(new BorderLayout(12, 12));
    /** Table component that displays the generated schedule. */
    private JTable scheduleTable;
    /** Button to close the window. */
    private final JButton resultsCloseBtn = new JButton("Close");
    /** Status label shown at the bottom of the window. */
    private final JLabel statusLabel = new JLabel("");

    /**
     * Creates and initializes the graphical view.
     * Builds all three steps, configures the main window and shows it.
     */
    public GraphicalView() {
        super("Round-Robin Schedule Generator");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setMinimumSize(new Dimension(760, 560));
        this.setLocationByPlatform(true);
        this.getAccessibleContext()
                .setAccessibleDescription("Main window of the Round-Robin Schedule Generator.");

        buildStepCountPanel();
        buildStepNamesPanel();
        buildResultsPanel();

        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        root.add(stepCountPanel, "step-count");
        root.add(stepNamesPanel, "step-names");
        root.add(resultsPanel, "results");

        this.setContentPane(root);
        this.setVisible(true);
    }

    /**
     * Builds the UI for step 1: selecting the number of teams.
     * Configures labels, mnemonics, tooltips, and focus traversal policy.
     */
    private void buildStepCountPanel() {

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Step 1/3 - Choose the number of teams:");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));
        title.getAccessibleContext()
                .setAccessibleDescription("Header for entering number of teams.");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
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
        ((JSpinner.DefaultEditor) teamCountSpinner.getEditor())
                .getTextField().setColumns(6);

        gbc.gridy = 1;
        gbc.gridwidth = 1;
        stepCountPanel.add(countLabel, gbc);
        gbc.gridx = 1;
        stepCountPanel.add(teamCountSpinner, gbc);

        teamCountNextBtn.setMnemonic(KeyEvent.VK_X);
        teamCountNextBtn.setToolTipText("Go to the team names step (Alt + X).");
        teamCountNextBtn.getAccessibleContext()
                .setAccessibleDescription("Button to proceed to the next step.");
        teamCountNextBtn.addActionListener(this);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        stepCountPanel.add(teamCountNextBtn, gbc);

        stepCountPanel.setFocusTraversalPolicy(
                new FocusTraversalOnOrder(
                        List.of(teamCountSpinner, teamCountNextBtn)
                ));
        stepCountPanel.setFocusTraversalPolicyProvider(true);
    }

    /**
     * Builds the UI for step 2: entering team names.
     * Creates the editable names table, wraps it in a scroll pane,
     * and adds navigation buttons with mnemonics and tooltips.
     */
    public void buildStepNamesPanel() {

        JLabel title = new JLabel("Step 2/3 - Enter the team names:");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));
        title.getAccessibleContext()
                .setAccessibleDescription("Header for entering team names.");

        namesModel = new DefaultTableModel(
                new Object[]{"Team name"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return true;
            }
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

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        namesBackBtn.setMnemonic(KeyEvent.VK_B);
        namesBackBtn.setToolTipText("Go back to team count step (Alt + B).");
        namesBackBtn.getAccessibleContext()
                .setAccessibleDescription("Button to return to the previous step.");
        namesBackBtn.addActionListener(this);

        namesAcceptBtn.setMnemonic(KeyEvent.VK_G);
        namesAcceptBtn.setToolTipText("Generate the schedule (Alt + G).");
        namesAcceptBtn.getAccessibleContext()
                .setAccessibleDescription("Button to accept names and generate schedule.");
        namesAcceptBtn.addActionListener(this);

        buttons.add(namesBackBtn);
        buttons.add(namesAcceptBtn);

        stepNamesPanel.add(top, BorderLayout.CENTER);
        stepNamesPanel.add(buttons, BorderLayout.SOUTH);

        stepNamesPanel.setFocusTraversalPolicy(
                new FocusTraversalOnOrder(
                        List.of(namesTable, namesBackBtn, namesAcceptBtn)
                ));

        stepNamesPanel.setFocusTraversalPolicyProvider(true);
    }

    /**
     * Builds the UI for step 3: displaying the generated schedule.
     * Configures a non-editable table wrapped in a scroll pane, a status bar,
     * and a close button.
     */
    private void buildResultsPanel() {
        JLabel title = new JLabel("Step 3/3 – Generated schedule:");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 16f));

        scheduleTable = new JTable();
        scheduleTable.setFillsViewportHeight(true);
        scheduleTable.setRowHeight(24);
        scheduleTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        scheduleTable.setToolTipText("Scroll horizontally or vertically to view all matches.");
        scheduleTable.getAccessibleContext()
                .setAccessibleDescription("Table displaying the round-robin schedule.");

        JScrollPane scroll = new JScrollPane(scheduleTable);
        scroll.setBorder(BorderFactory.createTitledBorder("Schedule (Rounds in columns)"));

        resultsCloseBtn.setMnemonic(KeyEvent.VK_C);
        resultsCloseBtn.setToolTipText("Close window (Alt + C).");
        resultsCloseBtn.getAccessibleContext()
                .setAccessibleDescription("Button to close the application window.");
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
                List.of(scheduleTable, resultsCloseBtn)
        ));
        resultsPanel.setFocusTraversalPolicyProvider(true);
    }

    /**
     * Shows a short initial status message in the UI.
     * Part of the View contract.
     */
    @Override
    public void helloMessage() {
        statusLabel.setText("Press OK");
    }

    /**
     * Shows an informational dialog message.
     *
     * @param message text to display
     */
    @Override
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Shows an error dialog message.
     *
     * @param error error description to display
     */
    @Override
    public void showError(String error) {
        JOptionPane.showMessageDialog(this, error, "Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Asks the user to provide the number of teams.
     *
     * Switches to step 1, focuses the spinner and blocks the controller thread
     * using a CountDownLatch until the user confirms with the "Next" button.
     *
     * @return the number of teams selected in the spinner
     */
    @Override
    public int askTeamsCount() {
        cards.show(root, "step-count");
        this.toFront();

        teamCountSpinner.requestFocusInWindow();
        countChosenLatch = new CountDownLatch(1);
        try {
            countChosenLatch.await();
        } catch (InterruptedException e) {
            // Intentionally ignored
        }

        return ((Number) teamCountSpinner.getValue()).intValue();
    }

    /**
     * Asks the user to provide team names.
     *
     * Prepares a table with exactly n rows (preserving existing edits when possible),
     * shows step 2, focuses the first cell and blocks until the user generates the schedule.
     *
     * @param n the expected number of teams (rows)
     * @return a list of team names in the order they appear in the table
     */
    @Override
    public List<String> askTeamNames(int n) {
        prepareNamesRowsForCount(n);

        cards.show(root, "step-names");
        SwingUtilities.invokeLater(() -> {
            namesTable.requestFocusInWindow();
            if (namesTable.getRowCount() > 0) namesTable.editCellAt(0, 0);
        });

        namesAcceptedLatch = new CountDownLatch(1);
        try {
            namesAcceptedLatch.await();
        } catch (InterruptedException e) {
            // Intentionally ignored
        }

        List<String> result = new ArrayList<>();
        for (int i = 0; i < namesModel.getRowCount(); i++) {
            Object v = namesModel.getValueAt(i, 0);
            result.add(v == null ? "" : v.toString().trim());
        }
        return result;
    }

    /**
     * Displays the generated round-robin schedule in the results table.
     * Rounds are shown as columns; matches within a round are listed in rows.
     *
     * @param schedule list of rounds; each round is a list of formatted match strings
     */
    @Override
    public void printSchedule(List<List<String>> schedule) {
        
        int rounds = schedule.size();
        int maxMatches = schedule.stream()
                .mapToInt(List::size)
                .max()
                .orElse(0);

        if (rounds == 0 || maxMatches == 0) {
            scheduleTable.setModel(new DefaultTableModel());
            statusLabel.setText("No schedule to display.");
            return;
        }

        
        List<String> columns = new ArrayList<>();
        for (int r = 0; r < rounds; r++) {
            columns.add("Round " + (r + 1));
        }

        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (String col : columns) {
            model.addColumn(col);
        }

        for (int m = 0; m < maxMatches; m++) {
            List<Object> row = new ArrayList<>();
            for (List<String> round : schedule) {
                row.add(m < round.size() ? round.get(m) : "");
            }
            model.addRow(row.toArray());
        }

        scheduleTable.setModel(model);


        for (int c = 0; c < rounds; c++) {
            scheduleTable.getColumnModel().getColumn(c).setPreferredWidth(180);
        }

        statusLabel.setText("Schedule generated (" + rounds + " rounds).");
        cards.show(root, "results");
        scheduleTable.requestFocusInWindow();
    }


    /**
     * Handles button clicks for all steps (Next, Back, Generate Schedule, Close).
     *
     * @param e the action event describing the source of the interaction
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        Object src = e.getSource();

        if (src == teamCountNextBtn) {
            int newCount = ((Number) teamCountSpinner.getValue()).intValue();

            if (namesAcceptedLatch != null && namesAcceptedLatch.getCount() > 0) {
                prepareNamesRowsForCount(newCount);
            }

            if (countChosenLatch != null && countChosenLatch.getCount() > 0) {
                countChosenLatch.countDown();
            }
            cards.show(root, "step-names");
            namesTable.requestFocusInWindow();

        } else if (src == namesBackBtn) {
            cards.show(root, "step-count");
            teamCountSpinner.requestFocusInWindow();

        } else if (src == namesAcceptBtn) {

            if (namesAcceptedLatch != null && namesAcceptedLatch.getCount() > 0) {
                for (int i = 0; i < namesModel.getRowCount(); i++) {
                    Object v = namesModel.getValueAt(i, 0);
                    if (v == null || v.toString().trim().isEmpty()) {
                        showError("Team name in row " + (i + 1) + " cannot be empty.");
                        namesTable.requestFocusInWindow();
                        namesTable.changeSelection(i, 0, false, false);
                        return;
                    }
                }
                namesAcceptedLatch.countDown();
            }
            cards.show(root, "results");

        } else if (src == resultsCloseBtn) {
            this.dispose();
        }
    }

    /**
     * Ensures the names table has exactly n rows, preserving any existing names.
     * If the new count is greater than the current number of rows, default names
     * (Team X) are added for the extra rows.
     *
     * @param n desired number of rows (teams)
     */
    private void prepareNamesRowsForCount(int n) {
        List<String> prev = new ArrayList<>();
        int old = namesModel.getRowCount();
        for (int i = 0; i < old; i++) {
            Object v = namesModel.getValueAt(i, 0);
            prev.add(v == null ? "" : v.toString());
        }
        namesModel.setRowCount(0);
        for (int i = 0; i < n; i++) {
            String val = (i < prev.size() && !prev.get(i).isBlank())
                    ? prev.get(i) : "Team " + (i + 1);
            namesModel.addRow(new Object[]{val});
        }
    }

    /**
     * Focus traversal policy that cycles through a fixed, explicit order of components.
     */
    private static class FocusTraversalOnOrder extends FocusTraversalPolicy {

        /** The ordered list of components used for Tab navigation. */
        private final List<Component> order;

        /**
         * Creates a traversal policy with an explicit focus order.
         *
         * @param order components in the order they should receive focus
         */
        FocusTraversalOnOrder(List<Component> order) {
            this.order = List.copyOf(order);
        }

        
        private int indexOf(Component c){
            int idx = order.indexOf(c);
            return (idx >= 0) ? idx : 0;
        }
        
        /**
         * Returns the component that should receive focus after the given component.
         *
         * @param aContainer the focus cycle root
         * @param aComponent the component that currently has focus
         * @return the next component in the cycle
         */
        @Override
        public Component getComponentAfter(Container aContainer, Component aComponent) {
            int idx = indexOf(aComponent);
            return order.get((idx + 1) % order.size());
        }

        /**
         * Returns the component that should receive focus before the given component.
         *
         * @param aContainer the focus cycle root
         * @param aComponent the component that currently has focus
         * @return the previous component in the cycle
         */
        @Override
        public Component getComponentBefore(Container aContainer, Component aComponent) {
           int idx = indexOf(aComponent);
           return order.get((idx - 1 + order.size()) % order.size());
        }

        /**
         * Returns the first component in the focus traversal cycle.
         *
         * @param aContainer the focus cycle root
         * @return the first component
         */
        @Override
        public Component getFirstComponent(Container aContainer) {
           return order.get(0);
        }

        /**
         * Returns the last component in the focus traversal cycle.
         *
         * @param aContainer the focus cycle root
         * @return the last component
         */
        @Override
        public Component getLastComponent(Container aContainer) {
            return order.get(order.size() - 1);
        }

        /**
         * Returns the default component to focus.
         *
         * @param aContainer the focus cycle root
         * @return the default component
         */
        @Override
        public Component getDefaultComponent(Container aContainer) {
            return order.get(0);
        }
    }
}
