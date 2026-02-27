package com.insurance.ui;

import com.insurance.model.*;
import com.insurance.service.*;
import com.insurance.util.JsonUtil;

import javax.swing.*;
import java.awt.*;

public class GUIUI {

    private PolicyServiceImpl service = new PolicyServiceImpl();

    public void start() {

        JFrame frame = new JFrame("Insurance Policy Management");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));

        JButton lifeBtn = new JButton("Add Life Policy");
        JButton healthBtn = new JButton("Add Health Policy");
        JButton viewBtn = new JButton("View Policies");
        JButton saveBtn = new JButton("Save to JSON");

        panel.add(lifeBtn);
        panel.add(healthBtn);
        panel.add(viewBtn);
        panel.add(saveBtn);

        frame.add(panel, BorderLayout.CENTER);

        // Add Life Policy
        lifeBtn.addActionListener(e -> {

            String name = JOptionPane.showInputDialog("Enter Policy Holder Name:");
            String premiumStr = JOptionPane.showInputDialog("Enter Premium Amount:");
            String termStr = JOptionPane.showInputDialog("Enter Term (Years):");

            if (name != null && premiumStr != null && termStr != null) {

                double premium = Double.parseDouble(premiumStr);
                int term = Integer.parseInt(termStr);

                int id = service.generatePolicyId();

                LifePolicy policy = new LifePolicy(id, name, premium, term);
                service.addPolicy(policy);

                JOptionPane.showMessageDialog(frame, "Life Policy Added Successfully.");
            }
        });

        // Add Health Policy
        healthBtn.addActionListener(e -> {

            String name = JOptionPane.showInputDialog("Enter Policy Holder Name:");
            String premiumStr = JOptionPane.showInputDialog("Enter Premium Amount:");
            String coverageStr = JOptionPane.showInputDialog("Enter Coverage Amount:");

            if (name != null && premiumStr != null && coverageStr != null) {

                double premium = Double.parseDouble(premiumStr);
                double coverage = Double.parseDouble(coverageStr);

                int id = service.generatePolicyId();

                HealthPolicy policy = new HealthPolicy(id, name, premium, coverage);
                service.addPolicy(policy);

                JOptionPane.showMessageDialog(frame, "Health Policy Added Successfully.");
            }
        });

        // View Policies
        viewBtn.addActionListener(e -> {

            if (service.getAllPolicies().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No policies available.");
                return;
            }

            StringBuilder builder = new StringBuilder();

            service.getAllPolicies().forEach(p -> {
                builder.append("ID: ").append(p.getPolicyId()).append("\n");
                builder.append("Holder: ").append(p.getPolicyHolderName()).append("\n");
                builder.append("Premium: ").append(p.getPremiumAmount()).append("\n");
                builder.append("Type: ").append(p.getPolicyType()).append("\n");
                builder.append("---------------------------\n");
            });

            JTextArea textArea = new JTextArea(builder.toString());
            textArea.setEditable(false);

            JOptionPane.showMessageDialog(frame, new JScrollPane(textArea));
        });

        // Save JSON
        saveBtn.addActionListener(e -> {
            JsonUtil.savePoliciesToJson(service.getAllPolicies());
            JOptionPane.showMessageDialog(frame, "Policies saved to JSON.");
        });

        frame.setVisible(true);
    }
}