package com.insurance.ui;

import com.insurance.model.*;
import com.insurance.service.*;
import com.insurance.util.JsonUtil;

import java.util.Scanner;

public class TerminalUI {

    private PolicyServiceImpl service = new PolicyServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    public void start() {

        while (true) {

            System.out.println("\n==== Insurance Policy Management ====");
            System.out.println("1. Add Life Policy");
            System.out.println("2. Add Health Policy");
            System.out.println("3. View Policies");
            System.out.println("4. Save to JSON");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    addLifePolicy();
                    break;

                case 2:
                    addHealthPolicy();
                    break;

                case 3:
                    viewPolicies();
                    break;

                case 4:
                    JsonUtil.savePoliciesToJson(service.getAllPolicies());
                    break;

                case 5:
                    System.out.println("Exiting application...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void addLifePolicy() {

        System.out.print("Enter Policy Holder Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Premium Amount: ");
        double premium = scanner.nextDouble();

        System.out.print("Enter Term (in years): ");
        int term = scanner.nextInt();
        scanner.nextLine();

        int id = service.generatePolicyId();

        LifePolicy policy = new LifePolicy(id, name, premium, term);
        service.addPolicy(policy);

        System.out.println("Life Policy Added Successfully.");
    }

    private void addHealthPolicy() {

        System.out.print("Enter Policy Holder Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Premium Amount: ");
        double premium = scanner.nextDouble();

        System.out.print("Enter Coverage Amount: ");
        double coverage = scanner.nextDouble();
        scanner.nextLine();

        int id = service.generatePolicyId();

        HealthPolicy policy = new HealthPolicy(id, name, premium, coverage);
        service.addPolicy(policy);

        System.out.println("Health Policy Added Successfully.");
    }

    private void viewPolicies() {

        if (service.getAllPolicies().isEmpty()) {
            System.out.println("No policies available.");
            return;
        }

        service.getAllPolicies()
                .forEach(Policy::displayPolicy);   // Lambda expression
    }
}