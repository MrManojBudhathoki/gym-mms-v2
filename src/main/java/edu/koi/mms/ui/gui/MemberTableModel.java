package edu.koi.mms.ui.gui;

import edu.koi.mms.model.Member;
import edu.koi.mms.model.PersonalTrainerMember;
import edu.koi.mms.service.MemberService;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MemberTableModel extends AbstractTableModel {
    private final String[] cols = {"ID","Type","Name","Email","Base Fee","Trainer Fee","Achieved","Amount"};
    private final List<Member> rows = new ArrayList<>();

    public void setData(List<Member> data){
        rows.clear();
        rows.addAll(data);
        fireTableDataChanged();
    }

    @Override public int getRowCount(){ return rows.size(); }
    @Override public int getColumnCount(){ return cols.length; }
    @Override public String getColumnName(int c){ return cols[c]; }

    @Override public Object getValueAt(int r, int c){
        Member m = rows.get(r);
        return switch (c){
            case 0 -> m.getId();
            case 1 -> m.getClass().getSimpleName();
            case 2 -> m.getName();
            case 3 -> m.getEmail();
            case 4 -> m.getBaseFee();
            case 5 -> (m instanceof PersonalTrainerMember p) ? p.getTrainerFee() : 0.0;
            case 6 -> m.getPerformance().isAchievedGoal();
            case 7 -> m.getFeeDetail().getAmount();
            default -> "";
        };
    }

    public Member getAt(int r){ return rows.get(r); }

    // Panel for table + actions
    public static class Panel extends JPanel {
        private final MemberService service;
        private final MemberTableModel model = new MemberTableModel();
        private final JTable table = new JTable(model);

        public Panel(MemberService service){
            super(new BorderLayout());
            this.service = service;

            model.setData(service.list());
            add(new JScrollPane(table), BorderLayout.CENTER);

            JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JButton add = new JButton("Add");
            JButton edit = new JButton("Edit Base Fee");
            JButton perf = new JButton("Toggle Achieved");
            JButton del = new JButton("Delete");
            JButton refresh = new JButton("Refresh");

            actions.add(add); actions.add(edit); actions.add(perf); actions.add(del); actions.add(refresh);
            add(actions, BorderLayout.NORTH);

            add.addActionListener(e -> {
                var dlg = new MemberFormDialog(service, SwingUtilities.getWindowAncestor(this));
                dlg.setVisible(true);
                refresh();
            });

            edit.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(this,"Select a row"); return; }
                Member m = model.getAt(row);
                String nf = JOptionPane.showInputDialog(this,"New base fee for " + m.getName(), m.getBaseFee());
                if (nf != null) {
                    try {
                        service.updateBaseFee(m.getId(), Double.parseDouble(nf));
                        refresh();
                    } catch (Exception ex){ JOptionPane.showMessageDialog(this, ex.getMessage()); }
                }
            });

            perf.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(this,"Select a row"); return; }
                Member m = model.getAt(row);
                boolean newVal = !m.getPerformance().isAchievedGoal();
                service.setPerformance(m.getId(), newVal);
                refresh();
            });

            del.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(this,"Select a row"); return; }
                Member m = model.getAt(row);
                int ok = JOptionPane.showConfirmDialog(this,"Delete " + m.getName() + "?","Confirm",JOptionPane.YES_NO_OPTION);
                if (ok == JOptionPane.YES_OPTION){
                    service.delete(m.getId());
                    refresh();
                }
            });

            refresh.addActionListener(e -> refresh());
        }

        private void refresh(){
            model.setData(service.list());
        }
    }
}