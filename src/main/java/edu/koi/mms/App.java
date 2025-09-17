package edu.koi.mms;

import edu.koi.mms.repository.CsvStorage;
import edu.koi.mms.repository.MemberRepository;
import edu.koi.mms.service.MemberService;
import edu.koi.mms.ui.gui.MainWindow;
import edu.koi.mms.ui.tbi.MemberMenu;

import javax.swing.*;
import java.nio.file.Path;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        boolean useGui = false;
        for (String a : args) if ("gui".equalsIgnoreCase(a)) useGui = true;

        Path dataPath = Path.of("data/member_data.csv");
        Path outDir   = Path.of("out");

        MemberRepository repo = new MemberRepository();
        CsvStorage storage = new CsvStorage();
        storage.ensureDirs(outDir);
        storage.loadMembers(dataPath, repo);

        MemberService service = new MemberService(repo, storage, dataPath, outDir);

        if (!useGui) {
            System.out.println("Choose Interface: [1] Text-Based (TBI)  [2] GUI");
            Scanner sc = new Scanner(System.in);
            useGui = "2".equals(sc.nextLine().trim());
        }

        if (useGui) SwingUtilities.invokeLater(() -> new MainWindow(service).setVisible(true));
        else new MemberMenu(service).start();
    }
}