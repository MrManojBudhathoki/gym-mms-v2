package edu.koi.mms.ui.gui;

import edu.koi.mms.service.MemberService;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    public MainWindow(MemberService service){
        super("MMS – Member Management (GUI)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Members", new MemberTableModel.Panel(service));
        tabs.add("Search / Sort", new SearchSortPanel(service));
        setContentPane(tabs);
    }
}