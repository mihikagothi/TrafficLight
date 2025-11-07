import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TrafficLightSystemGUI extends JFrame {
    private JCheckBox lightBox, roadBox, emergencyBox;
    private JTextArea resultArea;
    private JButton checkButton;
    private JLabel ruleLabel;

    public TrafficLightSystemGUI() {
        setTitle("Traffic Light Control System");
        setSize(480, 400); // increased window size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- UI Components ---
        lightBox = new JCheckBox("Traffic Light is Green (p)");
        roadBox = new JCheckBox("Road is Clear (q)");
        emergencyBox = new JCheckBox("Emergency Vehicle Passing (r)");

        // Updated descriptive rule label
        ruleLabel = new JLabel("<html><b>Rule:</b> Cars can move if (Light is Green ∧ Road is Clear) ∨ Emergency Vehicle Passing</html>");
        ruleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        ruleLabel.setForeground(Color.BLUE);

        // Increased text area size
        resultArea = new JTextArea(10, 40); // was (4, 25) — now taller & wider
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setPreferredSize(new Dimension(460, 200)); // enlarged scroll area

        checkButton = new JButton("Check Traffic Condition");
        checkButton.setFont(new Font("Arial", Font.BOLD, 13));

        // --- Panel Layout ---
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(lightBox);
        panel.add(roadBox);
        panel.add(emergencyBox);
        panel.add(checkButton);
        panel.add(ruleLabel);

        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // --- Action Listener ---
        checkButton.addActionListener(e -> evaluateLogic());

        setVisible(true);
    }

    private void evaluateLogic() {
        boolean p = lightBox.isSelected();
        boolean q = roadBox.isSelected();
        boolean r = emergencyBox.isSelected();

        // Logical evaluation
        boolean go = (p && q) || r; // Go = (p ∧ q) ∨ r

        // Display results
        StringBuilder sb = new StringBuilder();
        sb.append("--- Logical Evaluation ---\n");
        sb.append("Light Green (p): ").append(p).append("\n");
        sb.append("Road Clear (q): ").append(q).append("\n");
        sb.append("Emergency Vehicle (r): ").append(r).append("\n");
        sb.append("Rule: Go = (p ∧ q) ∨ r → ").append(go).append("\n\n");

        if (go)
            sb.append("✅ Cars can move. Safe to go!");
        else
            sb.append("🚫 Stop! It’s not safe to move.");

        resultArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TrafficLightSystemGUI::new);
    }
}
