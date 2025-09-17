package edu.koi.mms.ui.gui;

import edu.koi.mms.service.MemberService;

import javax.swing.*;
import java.awt.*;

public class MemberFormDialog extends JDialog {
    private final JTextField id = new JTextField(12);
    private final JTextField name = new JTextField(18);
    private final JTextField email = new JTextField(18);
    private final JTextField base = new JTextField(8);
    private final JTextField trainer = new JTextField(8);
    private final JComboBox<String> type = new JComboBox<>(new String[]{"REGULAR","TRAINER"});

    public MemberFormDialog(MemberService service, Window owner){
        super(owner, "Add Member", ModalityType.APPLICATION_MODAL);
        setSize(420, 260);
        setLocationRelativeTo(owner);

        JPanel form = new JPanel(new GridLayout(0,2,6,6));
        form.add(new JLabel("Type:"));   form.add(type);
        form.add(new JLabel("ID:"));     form.add(id);
        form.add(new JLabel("Name:"));   form.add(name);
        form.add(new JLabel("Email:"));  form.add(email);
        form.add(new JLabel("Base Fee:"));form.add(base);
        form.add(new JLabel("Trainer Fee:")); form.add(trainer);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton save = new JButton("Save");
        JButton cancel = new JButton("Cancel");
        buttons.add(save); buttons.add(cancel);

        setLayout(new BorderLayout(8,8));
        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        trainer.setEnabled(false);
        type.addActionListener(e -> trainer.setEnabled("TRAINER".equals(type.getSelectedItem())));

        save.addActionListener(e -> {
            try {
                if ("TRAINER".equals(type.getSelectedItem())) {
                    service.addTrainer(
                            id.getText().trim(),
                            name.getText().trim(),
                            email.getText().trim(),
                            Double.parseDouble(base.getText().trim()),
                            Double.parseDouble(trainer.getText().trim())
                    );
                } else {
                    service.addRegular(
                            id.getText().trim(),
                            name.getText().trim(),
                            email.getText().trim(),
                            Double.parseDouble(base.getText().trim())
                    );
                }
                dispose();
            } catch (Exception ex){
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancel.addActionListener(e -> dispose());
    }
}