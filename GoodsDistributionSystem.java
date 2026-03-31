//الشاشة الرئيسية 

package gpac1011;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class CLogin implements ActionListener{
	  
	  private JTextField T_userName;
	  private JPasswordField T_password;
	  private JFrame f_log;
	  private int attempts = 3; // عدد المحاولات المسموحة لتسجيل الدخول
	  private JButton Login; 
	  private String[][] DataUser = {{"Lena","Hazem"},{"123","888"}};//بيانات المستخدمين
	  
	  public CLogin() {
		  
		  f_log = new JFrame("تسجيل الدخول");
		  f_log.setSize(350, 220);
		  f_log.setLayout(new GridBagLayout());
		  GridBagConstraints gbc = new GridBagConstraints();
		  gbc.insets = new Insets(5,5,5,5);
		  //اسم المستخدم 
		  gbc.gridx=0;
		  gbc.gridy = 0;
		  f_log.add(new Label("اسم المستخدم"),gbc);
		  gbc.gridx=1;
		  T_userName = new JTextField(15);
		  T_userName.setFont(new Font("Arial",Font.PLAIN,14));
		  f_log.add(T_userName,gbc);
		  //كلمة المرور
		  gbc.gridx=0;
		  gbc.gridy =1;
		  f_log.add(new Label("كلمة السر "),gbc);
		  gbc.gridx=1;
		  T_password = new JPasswordField(15);
		  T_password.setFont(new Font("Arial",Font.PLAIN,14));
		  f_log.add(T_password,gbc);
		  //زر تسجيل الدخول 
		  gbc.gridx=0;
		  gbc.gridy =2;
		  gbc.gridwidth=2;
		  gbc.anchor = GridBagConstraints.CENTER;
		  
		   Login = new JButton("دخول ");
		  Login.setFont(new Font("Arial",Font.PLAIN,14));
		  Login.setBackground(new Color(0,150,255));
		  Login.setForeground(Color.WHITE);
		  f_log.add(Login,gbc);
           // الحدث
		  Login.addActionListener(this);
		  f_log.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		  f_log.setLocationRelativeTo(null);
		  f_log.setVisible(true);
		 
	
	  }
	  
	  public void actionPerformed(ActionEvent e) {
		  
		  String L_userName = T_userName.getText();
		  String L_passowrd = new String(T_password.getPassword());
		  if(checkLogin(L_userName,L_passowrd)) {
			  JOptionPane.showMessageDialog(f_log,
					  "نجاح","تسجيل الدخول ناجح",JOptionPane.INFORMATION_MESSAGE);
			  new secondScreen();
		  }else {
			  attempts--;//تقليل عدد المحاولات
			  if(attempts>0) {
				  JOptionPane.showMessageDialog(f_log,
						  "بيانات خاطئة"+"\n"+"تبقى لديك"+attempts+"خطأ","محاولات",JOptionPane.WARNING_MESSAGE);
			  }else {
				  
				  JOptionPane.showMessageDialog(f_log,
						  "تم استنفاذ جميع المحاولات"+"\n"+"خطأ","لن يمكنك تسجيل الدخول",JOptionPane.ERROR_MESSAGE);
				  Login.setEnabled(false);//تعطيل زر تسجيل الدخول
			  }
		  }
		  }
	  
	  private boolean checkLogin(String user , String pass) {
		  for(int i=0 ; i<DataUser[0].length;i++) {
			  if(DataUser[0][i].equals(user)&&DataUser[1][i].equals(pass)){
				  return true;
			  }
		  }
		  return false;
		  
	  }
        public static void main(String[] args) {
        	new CLogin();
        }
		  
	  }
	  
  \\الشاشة الثانوية
package gpac1011;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

public class secondScreen extends JFrame implements ActionListener{
	  
	  
	  public JButton b_goods,b_Exportedgoods,
	  b_Ourbranches,b_Statistics,b_Back;
	  
	  public secondScreen() {
		  setTitle("إدارة البضائع والفروع");
		  setSize(800, 400);
		  setLayout(new GridLayout(5,1,10,10));
		  setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		  
		  b_goods = new JButton("بصائع مستوردة");
		  b_Exportedgoods = new JButton("بصائع مصدرة إلى الأفرع");
		  b_Ourbranches = new JButton("فروعنا");
		  b_Statistics = new JButton("إحصائية");
		  b_Back = new JButton("رجوع");
		  
		  b_goods.addActionListener(this);
		  b_Exportedgoods.addActionListener(this);
		  b_Ourbranches.addActionListener(this);
		  b_Statistics.addActionListener(this);
		  b_Back.addActionListener(this);
		  
		  add(b_goods);
		  add(b_Exportedgoods);
		  add(b_Ourbranches);
		  add(b_Statistics);
		  add(b_Back);
		  
		  
		  setLocationRelativeTo(null);
		  setVisible(true);
		  
	  }
	  
	  
	  public void actionPerformed(ActionEvent e) {
		  
		  if(e.getSource() == b_goods ) {
			  new action_b_goods();
		  }else 
			  if(e.getSource() == b_Exportedgoods ) {
				  new action_b_Exportedgoods();
			  }else 
				  if(e.getSource() == b_Ourbranches ) {
					  new action_b_Ourbranches();
				  }else
					  if(e.getSource() == b_Statistics ) {
						  new action_b_Statistics();
					  }else
						  if(e.getSource() == b_Back ) {
							  new CLogin();//الرجوع لشاشة السابقة
							  dispose();
						  }
	  }
	  
  }
  \\شاشة زر بضائع مستوردة 
package gpac1011;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class action_b_goods extends JFrame implements ActionListener{
	  
	public JTextField NameGooda, numberGoods,
	DateGoods,CostGoods,Location;
	public JButton b_Complete ,b_back;
	
	//مصفوفة لتخزين البضائع
	  private static String[][] products = new String [20][5];
	  private static int productCount = 0;
	  
	  public action_b_goods() {
		  
		  this.setTitle("بضائع مستوردة");
		  this.setSize(800, 400);
		  this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		  this.setLayout(new GridLayout(7,1,5,5));
		  add(new JLabel("اسم البضاعة التي تم استيرادها"));
		  NameGooda = new JTextField();
		  add(NameGooda);
		  add(new JLabel("عددها "));
		  numberGoods = new JTextField();
		  add(numberGoods);
		  add(new JLabel("تاريخ وصولها إلى المستودعات الرئيسية "));
		  DateGoods = new JTextField();
		  add(DateGoods);
		  add(new JLabel("تكلفتها "));
		  CostGoods = new JTextField();
		  add(CostGoods);
		  add(new JLabel("مكان الإستيراد "));
		  Location = new JTextField();
		  add(Location);
		  
		  b_Complete = new JButton("إضافة ");
		  b_back = new JButton("رجوع");
		  
		  add(b_Complete);
		  add(b_back);
		  
		  b_Complete.addActionListener(this);
		  b_back.addActionListener(this);
		  this.setLocationRelativeTo(null);
		  this.setVisible(true);
	  }
	  
	  public void actionPerformed(ActionEvent e) {
		  if(e.getSource() == b_Complete ) {
			  
			  addProduct();
		  }else
			  if(e.getSource() == b_back ) {
				  new secondScreen();//الرجوع لشاشة السابقة
				  dispose();
			  }
	  }
	  
	  private void addProduct() {
		  if(productCount <20) {
			  //تخزين البيانات في المصفوفة
			  products[productCount][0]= NameGooda.getText();
			  products[productCount][1]= numberGoods.getText();
			  products[productCount][2]= DateGoods.getText();
			  products[productCount][3]= CostGoods.getText();
			  products[productCount][4]= Location.getText();
			  productCount++;
			  // مسح الحقول
			  clearFields();
			  //رسالة تأكيد
			  JOptionPane.showMessageDialog(this,
					  "نجاح","تم إضافة البضاعة بنجاح ",JOptionPane.INFORMATION_MESSAGE);
		  //عرض شاشة جديدة مع خيارين
			  new confirmS();  
		  }else {
			  JOptionPane.showMessageDialog(this,
					  "خطأ","تم الوصول للحد الأعلى من تخزين البضائع",JOptionPane.ERROR_MESSAGE);
		  }
	  }
	  private void clearFields() {
		  NameGooda.setText("");
		  numberGoods.setText("");
		  DateGoods.setText("");
		  CostGoods.setText("");
		  Location.setText("");
	  }
	  public static String[][] getProducts(){
		  return products;
	  }
	  
	  public static int getProductCount() {
		  return productCount;
	  }
  }
//شاشة لإستكمال الإجراءات
package gpac1011;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class confirmS extends JFrame {
	 
	 public confirmS() {
		 this.setTitle("إستكمال إجراءات ");
		 this.setSize(400, 200);
		 this.setLayout(new GridLayout(3,1));
		 JLabel messageLabel = new JLabel("تم إضافة البضاعة بنجاح ",SwingConstants.CENTER);
		 this.add(messageLabel);
		 JButton addMore = new JButton("إضافة بضائع أخرى ");
		 JButton b_Back = new JButton("الرجوع للشاشة السابقة ");
		 
		 addMore.addActionListener(e->{
			new action_b_goods(); // الرجوع لإضافة البضائع
		   dispose();
		 });
		 
		 b_Back.addActionListener(e->{
			 
			 new secondScreen();//الرجوع لشاشة السابقة
			  dispose();
		 });
		 
		 this.add(addMore);
		 this.add(b_Back);
		 this.setLocationRelativeTo(null);
		 this.setVisible(true);

	 }
	 
 }

\\شاشة زر بضائع مصدرة إلى الأفرع 
package gpac1011;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class action_b_Exportedgoods extends JFrame {
    
    private JButton b_GoodsCenter, b_Location, b_Back;
    private JPanel P_main;
    private static String[][] exportedProducts = new String[60][3]; // {Name, Quantity, Cost}
    private static int exportedProductCount = 0;

    public action_b_Exportedgoods() {
        setTitle("بضائع مصدرة إلى الأفرع");
        setSize(800, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        P_main = new JPanel(new GridLayout(3, 1, 10, 10));
        
        b_GoodsCenter = new JButton("عرض البضائع المتاحة في المستودع الرئيسي");
        b_Location = new JButton("مكان التوزيع");
        b_Back = new JButton("رجوع");
        
        P_main.add(b_GoodsCenter);
        P_main.add(b_Location);
        P_main.add(b_Back);
        
        add(P_main);
        
        b_GoodsCenter.addActionListener(e -> showAvailableGoods());
        b_Location.addActionListener(e -> selectBranch());
        b_Back.addActionListener(e -> {
            new secondScreen();
            dispose();
        });
        
        setVisible(true);
    }

    private void showAvailableGoods() {
        JFrame goodsFrame = new JFrame("البضائع المتاحة");
        goodsFrame.setSize(400, 300);
        goodsFrame.setLocationRelativeTo(null);
        
        String[] productNames = new String[action_b_goods.getProductCount()];
        for (int i = 0; i < action_b_goods.getProductCount(); i++) {
            productNames[i] = (i + 1) + ". " + action_b_goods.getProducts()[i][0]; // اسم البضاعة
        }
        
        JList<String> goodsList = new JList<>(productNames);
        JScrollPane scrollPane = new JScrollPane(goodsList);
        JButton selectButton = new JButton("اختيار");
        
        selectButton.addActionListener(e -> {
            int index = goodsList.getSelectedIndex();
            if (index != -1) {
                showProductDetails(index);
            } else {
                JOptionPane.showMessageDialog(goodsFrame, "الرجاء اختيار بضاعة!", "خطأ", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        goodsFrame.add(scrollPane, BorderLayout.CENTER);
        goodsFrame.add(selectButton, BorderLayout.SOUTH);
        goodsFrame.setVisible(true);
    }

    private void showProductDetails(int index) {
        String[] product = action_b_goods.getProducts()[index];
        String details = "اسم البضاعة: " + product[0] + "\n" +
                         "عددها: " + product[1] + "\n" +
                         "تاريخ الوصول: " + product[2] + "\n" +
                         "التكلفة: " + product[3] + "\n" +
                         "مكان الاستيراد: " + product[4];
        JOptionPane.showMessageDialog(this, details, "تفاصيل البضاعة", JOptionPane.INFORMATION_MESSAGE);
    }

    private void selectBranch() {
        JFrame branchFrame = new JFrame("اختار الفرع");
        branchFrame.setSize(400, 300);
        branchFrame.setLocationRelativeTo(null);
        
        String[] branches = {"فرع 1 - الزرقاء", "فرع 2 - عمان", "فرع 3 - إربد"};
        JList<String> branchList = new JList<>(branches);
        JScrollPane scrollPane = new JScrollPane(branchList);
        JButton selectButton = new JButton("اختيار");
        
        selectButton.addActionListener(e -> {
            int index = branchList.getSelectedIndex();
            if (index != -1) {
                enterDeliveryDetails(branches[index]);
            } else {
                JOptionPane.showMessageDialog(branchFrame, "الرجاء اختيار فرع!", "خطأ", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        branchFrame.add(scrollPane, BorderLayout.CENTER);
        branchFrame.add(selectButton, BorderLayout.SOUTH);
        branchFrame.setVisible(true);
    }

    private void enterDeliveryDetails(String branch) {
        JFrame deliveryFrame = new JFrame("تفاصيل التوصيل إلى " + branch);
        deliveryFrame.setSize(400, 300);
        deliveryFrame.setLayout(new GridLayout(4, 2));
        
        JTextField dateField = new JTextField();
        JTextField quantityField = new JTextField();
        JButton confirmButton = new JButton("تأكيد");
        
        deliveryFrame.add(new JLabel("تاريخ التوصيل:"));
        deliveryFrame.add(dateField);
        deliveryFrame.add(new JLabel("الكمية:"));
        deliveryFrame.add(quantityField);
        deliveryFrame.add(confirmButton);
        
        confirmButton.addActionListener(e -> {
            try {
                int quantity = Integer.parseInt(quantityField.getText());
                // حساب المبلغ المتوقع كربح
                double expectedProfit = calculateExpectedProfit(quantity);
                JOptionPane.showMessageDialog(deliveryFrame, "المبلغ المتوقع كربح: " + expectedProfit + " دينار", "نجاح", JOptionPane.INFORMATION_MESSAGE);
                
                // تحديث الكمية المتاحة
                updateAvailableGoods(quantity);
                
                // خيارات إضافية
                showPostDeliveryOptions();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(deliveryFrame, "يرجى إدخال رقم صحيح!", "خطأ", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        deliveryFrame.setVisible(true);
    }
    
    public static String[][] getExportedProducts() {
        return exportedProducts; // مصفوفة البضائع المصدرة
    }
    private double calculateExpectedProfit(int quantity) {
        double totalCost = 0;
        for (int i = 0; i < action_b_goods.getProductCount(); i++) {
            totalCost += Integer.parseInt(action_b_goods.getProducts()[i][3]) * quantity; // التكلفة لكل بضاعة
        }
        return totalCost * 0.20; // 20% ربح
    }

    private void updateAvailableGoods(int quantity) {
        for (int i = 0; i < action_b_goods.getProductCount(); i++) {
            int availableQuantity = Integer.parseInt(action_b_goods.getProducts()[i][1]);
            if (availableQuantity >= quantity) {
                action_b_goods.getProducts()[i][1] = String.valueOf(availableQuantity - quantity);
                break;
            }
        }
    }

    private void showPostDeliveryOptions() {
        JFrame optionsFrame = new JFrame("خيارات إضافية");
        optionsFrame.setSize(400, 200);
        optionsFrame.setLayout(new GridLayout(3, 1));
        
        JButton addMoreButton = new JButton("إضافة بضائع أخرى");
        JButton backButton = new JButton("الرجوع للشاشة السابقة");
        JButton mainMenuButton = new JButton("الرجوع للشاشة الرئيسية");
        
        addMoreButton.addActionListener(e -> {
            new action_b_goods(); // العودة لإضافة بضائع جديدة
            optionsFrame.dispose();
        });
        
        backButton.addActionListener(e -> {
            new action_b_Exportedgoods(); // العودة للشاشة السابقة
            optionsFrame.dispose();
        });
        
        mainMenuButton.addActionListener(e -> {
            new secondScreen(); // العودة للشاشة الرئيسية
            optionsFrame.dispose();
        });
        
      
        optionsFrame.add(addMoreButton);
        optionsFrame.add(backButton);
        optionsFrame.add(mainMenuButton);
        
        optionsFrame.setVisible(true);
    }
    
}
//شاشة زر فروعنا

package gpac1011;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class action_b_Ourbranches extends JFrame {
    
    private JButton b_allbranch, b_Delete, b_Edite, b_back;
    private DefaultListModel<String> branchModel;
    private JList<String> branchList;
    private ArrayList<String> branches;

    public action_b_Ourbranches() {
        JFrame branchFrame = new JFrame("فروعنا");
        branchFrame.setSize(400, 300);
        branchFrame.setLocationRelativeTo(null);
        branchFrame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        //الفروع التابعة للمحل
        branches = new ArrayList<>();
        branches.add("فرع 1 - الزرقاء");
        branches.add("فرع 2 - عمان");
        branches.add("فرع 3 - إربد");
        
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        
        b_allbranch = new JButton("عرض كافة الفروع");
        b_Delete = new JButton("حذف فرع");
        b_Edite = new JButton("تعديل المعلومات");
        b_back = new JButton("رجوع");
        
        panel.add(b_allbranch);
        panel.add(b_Delete);
        panel.add(b_Edite);
        panel.add(b_back);
        
        branchFrame.add(panel);
        branchFrame.setVisible(true);
        
        b_allbranch.addActionListener(e -> showAllBranches());
        b_Delete.addActionListener(e -> deleteBranch());
        b_Edite.addActionListener(e -> editBranch());
        b_back.addActionListener(e -> {
            new secondScreen(); // العودة للشاشة الرئيسية
            branchFrame.dispose();
        });
    }

    //عرض كل الفروع
    private void showAllBranches() {
        JFrame listFrame = new JFrame("عرض كافة الفروع");
        listFrame.setSize(400, 300);
        listFrame.setLocationRelativeTo(null);
        
        branchModel = new DefaultListModel<>();
        for (String branch : branches) {
            branchModel.addElement(branch);
        }
        
        branchList = new JList<>(branchModel);
        JScrollPane scrollPane = new JScrollPane(branchList);
        listFrame.add(scrollPane);
        
        listFrame.setVisible(true);
    }

    //حذف فرع
    private void deleteBranch() {
        JFrame deleteFrame = new JFrame("حذف فرع");
        deleteFrame.setSize(400, 300);
        deleteFrame.setLocationRelativeTo(null);
        
        branchModel = new DefaultListModel<>();
        for (String branch : branches) {
            branchModel.addElement(branch);
        }
        
        branchList = new JList<>(branchModel);
        JScrollPane scrollPane = new JScrollPane(branchList);
        JButton deleteButton = new JButton("حذف");
        
        deleteButton.addActionListener(e -> {
            int selectedIndex = branchList.getSelectedIndex();
            if (selectedIndex != -1) {
                branches.remove(selectedIndex);
                branchModel.remove(selectedIndex);
                JOptionPane.showMessageDialog(deleteFrame, "تم حذف الفرع بنجاح!", "نجاح", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(deleteFrame, "الرجاء اختيار فرع!", "خطأ", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        deleteFrame.add(scrollPane, BorderLayout.CENTER);
        deleteFrame.add(deleteButton, BorderLayout.SOUTH);
        deleteFrame.setVisible(true);
    }

    //التعديل على معلومات فرع
    private void editBranch() {
        JFrame editFrame = new JFrame("تعديل معلومات الفرع");
        editFrame.setSize(400, 200);
        editFrame.setLocationRelativeTo(null);
        
        branchModel = new DefaultListModel<>();
        for (String branch : branches) {
            branchModel.addElement(branch);
        }
        
        branchList = new JList<>(branchModel);
        JScrollPane scrollPane = new JScrollPane(branchList);
        JButton editButton = new JButton("تعديل");
        
        editButton.addActionListener(e -> {
            int selectedIndex = branchList.getSelectedIndex();
            if (selectedIndex != -1) {
                String selectedBranch = branches.get(selectedIndex);
                String[] parts = selectedBranch.split(" - ");
                String name = parts[0];
                String location = parts[1];
                
                JTextField nameField = new JTextField(name);
                JTextField locationField = new JTextField(location);
                
                JPanel panel = new JPanel(new GridLayout(2, 2));
                panel.add(new JLabel("اسم الفرع:"));
                panel.add(nameField);
                panel.add(new JLabel("موقع الفرع:"));
                panel.add(locationField);
                
                int result = JOptionPane.showConfirmDialog(editFrame, panel, "تعديل معلومات الفرع", JOptionPane.OK_CANCEL_OPTION);
                if (result == JOptionPane.OK_OPTION) {
                    branches.set(selectedIndex, nameField.getText() + " - " + locationField.getText());
                    branchModel.set(selectedIndex, nameField.getText() + " - " + locationField.getText());
                    JOptionPane.showMessageDialog(editFrame, "تم تعديل المعلومات بنجاح!", "نجاح", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(editFrame, "الرجاء اختيار فرع!", "خطأ", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        editFrame.add(scrollPane, BorderLayout.CENTER);
        editFrame.add(editButton, BorderLayout.SOUTH);
        editFrame.setVisible(true);
    }
}
//شاشة زر إحصائية
package gpac1011;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class action_b_Statistics extends JFrame{
	//للحصول على البضائع المستوردة
	private static String[][] importedProducts =action_b_goods.getProducts();
	//لحصول عللا البضائع المصدرة 
	private static String[][] exportedProducts =action_b_Exportedgoods.getExportedProducts();
	
	public action_b_Statistics() {
		this.setTitle("الإحصائيات");
		this.setSize(400, 300);
		this.setLayout(new GridLayout(4,1));
		//حساب النسب وصافي الربح
		
		double importPercentage = calculateImportPercentage();
		double exportPercentage = calculateExportPercentage();
		double netProfit = calculateNetProfit();
		
		//لعرض الإحصائيات
		add(new JLabel("نسبة الإستيراد :"+importPercentage+"%"));
		add(new JLabel("نسبة التصدير :"+exportPercentage+"%"));
		add(new JLabel("صافي الربح المتوقع :"+netProfit+"دينار"));
		JButton b_back = new JButton("رجوع");
		b_back.addActionListener(e->{
			dispose();//إغلاق نافذة الاحصائيات
		});

		add(b_back);
		setLocationRelativeTo(null);
		setVisible(true);
	
	}
	private double calculateImportPercentage() {
		int totalImport = getTotalImport();
		return (totalImport+getTotalExported()>0)?(double)totalImport/(totalImport
			+getTotalExported())*100:0;
	}

	private double calculateExportPercentage() {
		
		return (getTotalImport()+getTotalExported()>0)?(double)getTotalExported()/(getTotalImport()+getTotalExported())*100:0;
	}
	
	private int getTotalImport() {
		int totalI=0;
		for(String[] product:importedProducts) {
			if(product[1]!=null && !product[1].isEmpty()) {
				totalI+= Integer.parseInt(product[1]);//جمع الكميات
				
			}
		}return totalI;
	}
	
	private int getTotalExported() {
		int totalE =0;
		for( String[] product : exportedProducts) {
			if(product[1]!=null && !product[1].isEmpty()) {
				totalE+= Integer.parseInt(product[1]);//جمع الكميات
				
			}
		}return totalE;
		
	}
	private double calculateNetProfit() {
		double totalCost =0;
		for( String[] product : exportedProducts) {
			if(product[1]!=null && !product[1].isEmpty()&&product[2]!=null
					&& product[2].isEmpty()) {
				int Q = Integer.parseInt(product[1]);
				double cost = Double.parseDouble(product[2]);
				totalCost+=Q*cost;//حساب التكلفة الإجمالية للبضائع المصدرة
			}
			}
		//على فرض الربح من التكلفة الإجمالية =20%
		return totalCost*0.20;
	}
	
}
