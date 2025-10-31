import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.formdev.flatlaf.FlatClientProperties;

public class BestFit implements ActionListener{
    
    private Schedulingframe frame;
    JPanel bestfitpanel;
    private JTextField rowstxtfld;
    private JButton executebtn;
    private int rowscount;
    private JTable table, table1;

    BestFit(Schedulingframe frame) {
        this.frame = frame;
        
        bestfitpanel = new JPanel(null);
        bestfitpanel.setBounds(50, 60, 880, 550);
        bestfitpanel.setBackground(new Color(0x4ECDC4));
        bestfitpanel.putClientProperty(FlatClientProperties.STYLE, "arc: 30");
        
        JLabel title = new JLabel("BEST FIT");
		title.setBounds(450, 50, 400, 60);
		title.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 60));
		title.setForeground(Color.white);
        
        frame.add(bestfitpanel);
        bestfitpanel.add(title);
        function();
    }
    
    void function() {
        String[] columns = {"Job Number", "Memory Requested"};
        Object[][] data = {};
        table = new JTable(new DefaultTableModel(data, columns));
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(10, 10, 250, 250);
        scroll.putClientProperty(FlatClientProperties.STYLE, "arc: 30");
        
        rowstxtfld = new JTextField();
        rowstxtfld.setBounds(15, 270, 120, 30);
        rowstxtfld.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Enter process...");
        rowstxtfld.putClientProperty(FlatClientProperties.STYLE, "arc: 30");
        rowstxtfld.addActionListener(this);
        
        executebtn = new JButton("EXECUTE");
        executebtn.setBounds(140, 270, 120, 30);
        executebtn.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 16));
        executebtn.setForeground(Color.white);
        executebtn.putClientProperty(FlatClientProperties.STYLE, "arc: 50; borderColor: #4ECDC4");
        executebtn.setBackground(new Color(0x555555));
        executebtn.addActionListener(this);
        
        bestfitpanel.add(executebtn);
        bestfitpanel.add(rowstxtfld);
        bestfitpanel.add(scroll);
        
        String[] columns1 = {"Memory Block Size", "Job Number", "Jon Size", "Status", "Internal Fragmentation"};
        Object[][] data1 = {};
        table1 = new JTable(new DefaultTableModel(columns1, 0));
        JScrollPane scroll1 = new JScrollPane(table1);
        scroll1.setBounds(10, 315, 860, 225);
        scroll1.putClientProperty(FlatClientProperties.STYLE, "arc: 30");
        
        bestfitpanel.add(scroll1);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == executebtn) {
            int[] memory = new int[rowscount];        
            int[] blocksize = new int[rowscount];
            boolean[] used = new boolean[rowscount];  
            String temp;

            for (int x = 0; x < rowscount; x++) {
                memory[x] = Integer.parseInt(table.getValueAt(x, 1).toString());
                blocksize[x] = Integer.parseInt(table1.getValueAt(x, 0).toString());                            
            }    

            for (int x = 0; x < rowscount; x++) {
                int bestIndex = -1;
                int bestSize = 999;
                
                for (int y = 0; y < rowscount; y++) {
                    if (used[y]) continue;
                    if (memory[x] <= blocksize[y]) {
                        if (blocksize[y] - memory[x] < bestSize) {
                            bestSize = blocksize[y] - memory[x];
                            bestIndex = y;
                        }
                    }
                }
                
                if (bestIndex != -1) {
                    used[bestIndex] = true;
                    table1.setValueAt("Job " + (x + 1), bestIndex, 1);     
                    table1.setValueAt(memory[x], bestIndex, 2);           
                    table1.setValueAt("Busy", bestIndex, 3);          
                    table1.setValueAt(blocksize[bestIndex] - memory[x], bestIndex, 4); 
                }
            }

            for (int b = 0; b < rowscount; b++) {
                temp = table1.getValueAt(b, 3) == null ? "" : table1.getValueAt(b, 3).toString();
                if (!temp.equals("Busy")) {  
                    table1.setValueAt("Free", b, 3);
                }
            }

            int sumBlock = 0;
            for (int size : blocksize) {
                sumBlock += size;
            }
            
            int sumJob = 0;
            for (int i = 0; i < rowscount; i++) {
                temp = table1.getValueAt(i, 3) == null ? "" : table1.getValueAt(i, 3).toString();
                if (temp.equals("Busy")) {
                    sumJob += Integer.parseInt(table1.getValueAt(i, 2).toString());
                }
            }
            DefaultTableModel model = (DefaultTableModel) table1.getModel();
            if (model.getRowCount() > rowscount) {
                model.removeRow(model.getRowCount() - 1);
            }
            model.addRow(new Object[]{sumBlock, "", sumJob, "", ""});
        }
        
        if (e.getSource() == rowstxtfld) {
            try {
                ((DefaultTableModel)table.getModel()).setRowCount(0);
                rowscount = Integer.parseInt(rowstxtfld.getText());
                rowstxtfld.setText("");
                DefaultTableModel model = (DefaultTableModel) table.getModel();
                for (int x = 0; x < rowscount; x++) {
                    model.addRow(new Object[]{"Job " + (x + 1), ""});
                }
                ((DefaultTableModel)table1.getModel()).setRowCount(rowscount);
            } catch (Exception e1) {
                System.out.println("INVALID INTEGER");
                rowstxtfld.setText("");
            }
        }
    }
}