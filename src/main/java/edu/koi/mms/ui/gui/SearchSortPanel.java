package edu.koi.mms.ui.gui;

import edu.koi.mms.model.Member;
import edu.koi.mms.service.MemberService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SearchSortPanel extends JPanel {
    private final MemberService service;
    private final JTextArea out = new JTextArea(16, 80);

    public SearchSortPanel(MemberService service){
        super(new BorderLayout(8,8));
        this.service = service;

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField query = new JTextField(20);
        JButton linear = new JButton("Search Name (Linear)");
        JButton binary = new JButton("Search ID (Binary)");
        JButton sortName = new JButton("Sort by Name (Bubble)");
        JButton sortFee  = new JButton("Sort by Fee (Selection)");

        top.add(new JLabel("Query/ID:"));
        top.add(query);
        top.add(linear);
        top.add(binary);
        top.add(sortName);
        top.add(sortFee);

        out.setEditable(false);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(out), BorderLayout.CENTER);

        linear.addActionListener(e -> {
            List<Member> res = service.searchByNameLinear(query.getText().trim());
            printList("Linear Search (name contains): " + query.getText(), res);
        });

        binary.addActionListener(e -> {
            var m = service.binarySearchById(query.getText().trim());
            if (m == null) out.setText("Binary Search: " + query.getText() + " → not found");
            else out.setText("Binary Search found:\n" + render(m));
        });

        sortName.addActionListener(e -> printList("Sorted by Name (Bubble)", service.sortByNameBubble()));
        sortFee.addActionListener(e -> printList("Sorted by Fee (Selection)", service.sortByFeeSelection()));
    }

    private void printList(String title, List<Member> list){
        StringBuilder sb = new StringBuilder(title).append("\n----------------------\n");
        for (Member m : list) sb.append(render(m)).append("\n");
        out.setText(sb.toString());
    }

    private String render(Member m){
        return "%s  |  %s  |  fee=%.2f  |  achieved=%s"
                .formatted(m.getId(), m.getName(), m.getFeeDetail().getAmount(), m.getPerformance().isAchievedGoal());
    }
}