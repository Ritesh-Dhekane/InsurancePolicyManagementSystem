package com.insurance.util;

import com.insurance.model.Policy;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class JsonUtil {

    public static void savePoliciesToJson(List<Policy> policies) {

        try (FileWriter writer = new FileWriter("data/policies.json")) {

            writer.write("[\n");

            for (int i = 0; i < policies.size(); i++) {

                Policy p = policies.get(i);

                writer.write("  {\n");
                writer.write("    \"id\": " + p.getPolicyId() + ",\n");
                writer.write("    \"holder\": \"" + p.getPolicyHolderName() + "\",\n");
                writer.write("    \"premium\": " + p.getPremiumAmount() + ",\n");
                writer.write("    \"type\": \"" + p.getPolicyType() + "\"\n");
                writer.write("  }");

                if (i < policies.size() - 1) {
                    writer.write(",");
                }
                writer.write("\n");
            }

            writer.write("]");
            System.out.println("Policies saved to JSON.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}