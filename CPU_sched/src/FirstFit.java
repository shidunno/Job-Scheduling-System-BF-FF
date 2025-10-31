import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import com.formdev.flatlaf.FlatClientProperties;

public class FirstFit implements ActionListener{
	
	private Schedulingframe frame;
	JPanel firstfitpanel;
	private JTextField rowstxtfld;
	private JButton executebtn;
	private int rowscount;
	private JTable table, table1;

	FirstFit(Schedulingframe frame) {
		this.frame = frame;
		
		firstfitpanel = new JPanel(null);
		firstfitpanel.setBounds(50, 60, 880, 550);
		firstfitpanel.setBackground(new Color(0xFF6B6B));
		firstfitpanel.putClientProperty(FlatClientProperties.STYLE, "arc: 30");
		
		JLabel title = new JLabel("FIRST FIT");
		title.setBounds(450, 50, 400, 60);
		title.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 60));
		title.setForeground(Color.white);

		
		frame.add(firstfitpanel);
		firstfitpanel.add(title);
		function();
	}
	
	void function() {
		//input table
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
		executebtn.putClientProperty(FlatClientProperties.STYLE, "arc: 50; borderColor: #FF6B6B");
		executebtn.setBackground(new Color(0x555555));
		executebtn.addActionListener(this);
		
		firstfitpanel.add(executebtn);
		firstfitpanel.add(rowstxtfld);
		firstfitpanel.add(scroll);
		
		//output table
		String[] columns1 = {"Memory Block Size", "Job Number", "Jon Size", "Status", "Internal Fragmentation"};
		Object[][] data1 = {};
		table1 = new JTable(new DefaultTableModel(columns1, 0));
		JScrollPane scroll1 = new JScrollPane(table1);
		scroll1.setBounds(10, 315, 860, 225);
		scroll1.putClientProperty(FlatClientProperties.STYLE, "arc: 30");
		
		firstfitpanel.add(scroll1);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource() == executebtn) {
	        int[] memory = new int[rowscount];		
	        int[] blocksize = new int[rowscount];
	        boolean[] used = new boolean[rowscount];  
	        String temp;

	        // get inputs
	        for (int x = 0; x < rowscount; x++) {
	            memory[x] = Integer.parseInt(table.getValueAt(x, 1).toString());
	            blocksize[x] = Integer.parseInt(table1.getValueAt(x, 0).toString());							
	        }	
	        
	        //mark variables used if passed
	        for (int x = 0; x < rowscount; x++) {
	            boolean allocated = false; 
	            for (int y = 0; y < rowscount; y++) {
	                if (used[y]) continue;
	                if (memory[x] <= blocksize[y]) { 
	                    used[y] = true;  
	                    table1.setValueAt("Job " + (x + 1), y, 1);     
	                    table1.setValueAt(memory[x], y, 2);           
	                    table1.setValueAt("Busy", y, 3);          
	                    table1.setValueAt(blocksize[y] - memory[x], y, 4); 
	                    allocated = true;
	                    break; 
	                }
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
	        
	        //getting sum loop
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
			//generate blank cell depends on input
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
				System.out.println("ERROR");
				rowstxtfld.setText("");
			}
		}
	}
}