package edu.koi.mms.repository;

import edu.koi.mms.model.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CsvStorage {

    public void ensureDirs(Path outDir){
        try { Files.createDirectories(outDir); } catch (IOException ignored) {}
    }

    public void loadMembers(Path path, MemberRepository repo){
        if (!Files.exists(path)) return;
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line = br.readLine(); // header
            while ((line = br.readLine()) != null) {
                String[] t = line.split(",", -1);
                if (t.length < 6) continue;
                String id = t[0].trim();
                String type = t[1].trim();
                String name = t[2].trim();
                String email = t[3].trim();
                double base = Double.parseDouble(t[4].trim());
                boolean achieved = Boolean.parseBoolean(t[5].trim());
                double trainer = (t.length >= 7 && !t[6].isBlank()) ? Double.parseDouble(t[6].trim()) : 0.0;

                Member m = "TRAINER".equalsIgnoreCase(type)
                        ? new PersonalTrainerMember(id, name, email, base, trainer)
                        : new RegularMember(id, name, email, base);
                m.getPerformance().setAchievedGoal(achieved);
                m.calculateFee();
                repo.add(m);
            }
        } catch (Exception e){
            System.err.println("Failed to load CSV: " + e.getMessage());
        }
    }

    public void saveMembers(Path path, List<Member> members){
        try {
            Files.createDirectories(path.getParent());
            try (BufferedWriter bw = Files.newBufferedWriter(path)) {
                bw.write("id,type,name,email,baseFee,performance,trainerFee");
                bw.newLine();
                for (Member m : members) {
                    String type = (m instanceof PersonalTrainerMember) ? "TRAINER" : "REGULAR";
                    double trainer = (m instanceof PersonalTrainerMember p) ? p.getTrainerFee() : 0.0;
                    bw.write(String.join(",",
                            safe(m.getId()),
                            type,
                            safe(m.getName()),
                            safe(m.getEmail()),
                            String.valueOf(m.getBaseFee()),
                            String.valueOf(m.getPerformance().isAchievedGoal()),
                            String.valueOf(trainer)
                    ));
                    bw.newLine();
                }
            }
        } catch (IOException e){
            System.err.println("Failed to save CSV: " + e.getMessage());
        }
    }

    private String safe(String s){ return s == null ? "" : s.replace(",", " "); }
}