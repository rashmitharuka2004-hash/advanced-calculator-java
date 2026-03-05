import java.awt.BorderLayout; 
import java.awt.Button; 
import java.awt.Color; 
import java.awt.Cursor; 
import java.awt.Font; 
import java.awt.Frame; 
import java.awt.GridLayout; 
import java.awt.Menu; 
import java.awt.MenuBar; 
import java.awt.MenuItem; 
import java.awt.Panel; 
import java.awt.TextField; 
import java.awt.Toolkit; 
import java.awt.datatransfer.Clipboard; 
import java.awt.datatransfer.DataFlavor; 
import java.awt.datatransfer.StringSelection; 
import java.awt.datatransfer.Transferable; 
import java.awt.datatransfer.UnsupportedFlavorException; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.awt.event.WindowAdapter; 
import java.awt.event.WindowEvent; 
import java.io.IOException; 
import java.util.logging.Level; 
import java.util.logging.Logger; 

class calListner extends WindowAdapter{ 
 
 @Override
 public void windowClosing(WindowEvent e){ 
 System.exit(0); 
 } 
} 
 public class calculator implements ActionListener{ 
 
 Frame f1; 
 Panel p1,p2; 
 Color c1,c2,c3,c4,c5,c6,c7,c8; 
 MenuItem mi1,mi2,mi3,mi4,mi5,mi6,mi7,mi8,mi9; 
 Button b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12,b13,b14,b15 
 ,b16,b17,b18,b19,b20,b21,b22,b23,b24,b25,b26,b27,b28; 
 TextField tf; 
 String fv,sv,op,val; 
 double fdv,sdv,tot; 
 private double memory;
 calculator(){ 
     memory = 0;
 //default theme colors 
 //orange
 c1 = new Color(255,102,0); 
 //black 
 c2 = new Color(0,0,0); 
 //white 
 c3 = new Color(255,255,255); 
 //dark grey 
 c4 = new Color(90,90,90); 
 //light grey 
 c5 = new Color(211, 211, 211); 
 // light orange
 c6 = new Color (238,193,141); 
 // light ash 
 c7 = new Color(224,224,224); 
 
 //Fonts 
 Font font1 = new Font("Cambria Math", Font.BOLD, 24); 
 Font font2 = new Font("Tahoma", Font.BOLD, 24); 
 Font font3 = new Font("Tahoma", Font.BOLD, 13); 
 
 //cursor 
 Cursor cr1 = new Cursor(Cursor.HAND_CURSOR); 
 
 //Frame 
 Frame f1 =new Frame(); 
 f1.setBackground(c3); 
 f1.addWindowListener(new calListner()); 
 f1.setBounds(500, 300, 300, 400); 
 f1.setTitle("Calculator"); 
 
 //MenuBar 
 MenuBar mbar= new MenuBar(); 
 mbar.setFont(font3); 
 Menu m1=new Menu("View"); 
 Menu m2=new Menu("Edit"); 
 Menu m3=new Menu("Theme"); 
 Menu m4=new Menu("Options"); 
 
 m1.setFont(font3); 
 m2.setFont(font3); 
 m3.setFont(font3); 
 m4.setFont(font3); 
 
 mi1=new MenuItem("Standard"); 
 mi2=new MenuItem("Scientific"); 
 mi3=new MenuItem("Copy"); 
 mi7=new MenuItem("Paste"); 
 mi4=new MenuItem("Light"); 
 mi5=new MenuItem("Dark"); 
 mi6=new MenuItem("New window"); 
 mi8=new MenuItem("Help"); 
 mi9=new MenuItem("About"); 
 
 mi1.setFont(font3); 
 mi2.setFont(font3); 
 mi3.setFont(font3); 
 mi4.setFont(font3); 
 mi5.setFont(font3); 
 mi6.setFont(font3); 
 mi7.setFont(font3); 
 mi8.setFont(font3); 
 mi9.setFont(font3); 
 
 m1.add(mi6); 
 m1.add(mi1); 
 m1.add(mi2); 
 m2.add(mi3); 
 m2.add(mi7); 
 m3.add(mi4); 
 m3.add(mi5); 
 m4.add(mi8); 
 m4.add(mi9); 
 
 mbar.add(m1); 
 mbar.add(m2); 
 mbar.add(m3); 
 mbar.add(m4); 
 f1.setMenuBar(mbar); 
 
 //panels 
 p1 = new Panel(); 
 p2 = new Panel(); 
 GridLayout g1= new GridLayout(7, 4, 7, 7); 
 
 //panelColors 
 p1.setBackground(c4); 
 p2.setBackground(c5); 
 
 //buttons 
 b1 = new Button("MR");
 b2 = new Button("MnR");
 b3 = new Button("M+");
 b4 = new Button("M-");
 b5 = new Button("%");
 b6 = new Button("CE");
 b7 = new Button("C");
 b8 = new Button("<=");
 b9 = new Button("1/x");
 b10 = new Button("x²");
 b11 = new Button("√");
 b12 = new Button("/");
 b13 = new Button("7");
 b14 = new Button("8");
 b15 = new Button("9");
 b16 = new Button("*");
 b17 = new Button("4");
 b18 = new Button("5");
 b19 = new Button("6");
 b20 = new Button("-");
 b21 = new Button("1");
 b22 = new Button("2");
 b23 = new Button("3");
 b24 = new Button("+");
 b25 = new Button("+/-");
 b26 = new Button("0");
 b27 = new Button(".");
 b28 = new Button("=");  
 
 b1.setFont(font2); 
 b2.setFont(font2); 
 b3.setFont(font2); 
 b4.setFont(font2); 
 b5.setFont(font2); 
 b6.setFont(font2); 
 b7.setFont(font2); 
 b8.setFont(font2); 
 b9.setFont(font2); 
 b10.setFont(font2); 
 
 b11.setFont(font2); 
 b12.setFont(font2); 
 b13.setFont(font1); 
 b14.setFont(font1); 
 b15.setFont(font1); 
 b16.setFont(font2); 
 b17.setFont(font1); 
 b18.setFont(font1); 
 b19.setFont(font1); 
 b20.setFont(font2); 
 b21.setFont(font1); 
 b22.setFont(font1); 
 b23.setFont(font1); 
 b24.setFont(font2);
 b25.setFont(font2); 
 b26.setFont(font1); 
 b27.setFont(font2); 
 b28.setFont(font2);
 
 b1.setBackground(c2); 
 b2.setBackground(c2); 
 b3.setBackground(c2); 
 b4.setBackground(c2); 
 b5.setBackground(c2); 
 b6.setBackground(c2); 
 b10.setBackground(c2); 
 b11.setBackground(c2); 
 b15.setBackground(c2); 
 b16.setBackground(c2); 
 b20.setBackground(c2); 
 b21.setBackground(c2); 
 b22.setBackground(c2); 
 b24.setBackground(c2);
 b25.setBackground(c2); 
 b26.setBackground(c2); 
 b27.setBackground(c2); 
 b28.setBackground(c2);
  
 b7.setBackground(c2); 
 b8.setBackground(c2); 
 b9.setBackground(c2); 
 b12.setBackground(c2); 
 b13.setBackground(c2); 
 b14.setBackground(c2); 
 b17.setBackground(c2); 
 b18.setBackground(c2); 
 b19.setBackground(c2); 
 b23.setBackground(c2); 
 
 b1.setForeground(c1); 
 b2.setForeground(c1); 
 b3.setForeground(c1); 
 b4.setForeground(c1); 
 b5.setForeground(c1); 
 b6.setForeground(c1); 
 b10.setForeground(c1); 
 b11.setForeground(c1); 
 b15.setForeground(c3); 
 b16.setForeground(c1); 
 b20.setForeground(c1); 
 b21.setForeground(c3); 
 b22.setForeground(c3); 
 b24.setForeground(c1);
 b25.setForeground(c1); 
 b26.setForeground(c3); 
 b27.setForeground(c1); 
 b28.setForeground(c1);

 b7.setForeground(c1); 
 b8.setForeground(c1); 
 b9.setForeground(c1); 
 b12.setForeground(c1); 
 b13.setForeground(c3); 
 b14.setForeground(c3); 
 b17.setForeground(c3); 
 b18.setForeground(c3); 
 b19.setForeground(c3); 
 b23.setForeground(c3); 

 b1.setCursor(cr1); 
 b2.setCursor(cr1); 
 b3.setCursor(cr1); 
 b4.setCursor(cr1); 
 b5.setCursor(cr1); 
 b6.setCursor(cr1); 
 b7.setCursor(cr1); 
 b8.setCursor(cr1); 
 b9.setCursor(cr1); 
 b10.setCursor(cr1); 
 b11.setCursor(cr1); 
 b12.setCursor(cr1); 
 b13.setCursor(cr1); 
 b14.setCursor(cr1); 
 b15.setCursor(cr1); 
 b16.setCursor(cr1); 
 b17.setCursor(cr1); 
 b18.setCursor(cr1); 
 b19.setCursor(cr1); 
 b20.setCursor(cr1); 
 b21.setCursor(cr1); 
 b22.setCursor(cr1); 
 b23.setCursor(cr1); 
 b24.setCursor(cr1); 
 b25.setCursor(cr1); 
 b26.setCursor(cr1); 
 b27.setCursor(cr1); 
 b28.setCursor(cr1);
 ;
 //textField 
 tf=new TextField(22); 
 tf.setFont(font1); 
 tf.setSize(260,100); 
 tf.setForeground(c3); 
 tf.setBackground(c2); 
 tf.setEditable(false); 
 
 //addcomponentstocontainers 
 p2.add(b1); 
 p2.add(b2); 
 p2.add(b3); 
 p2.add(b4); 
 p2.add(b5); 
 p2.add(b6); 
 p2.add(b7); 
 p2.add(b8); 
 p2.add(b9); 
 p2.add(b10); 
 p2.add(b11); 
 p2.add(b12); 
 p2.add(b13); 
 p2.add(b14); 
 p2.add(b15); 
 p2.add(b16); 
 p2.add(b17); 
 p2.add(b18); 
 p2.add(b19); 
 p2.add(b20); 
 p2.add(b21); 
 p2.add(b22); 
 p2.add(b23); 
 p2.add(b24);
 p2.add(b25); 
 p2.add(b26); 
 p2.add(b27); 
 p2.add(b28);
 
 p1.add(tf); 
 
 p2.setLayout(g1); 
 p2.setBackground(c2); 
 
 f1.add(p1); 
 f1.add(p2); 
 f1.add(p1, BorderLayout.PAGE_START); 
 f1.add(p2, BorderLayout.CENTER); 
 
 //buttonstoactionlistner 
 b1.addActionListener(this); 
 b2.addActionListener(this); 
 b3.addActionListener(this); 
 b4.addActionListener(this); 
 b5.addActionListener(this); 
 b6.addActionListener(this); 
 b7.addActionListener(this); 
 b8.addActionListener(this); 
 b9.addActionListener(this); 
 b10.addActionListener(this); 
 b11.addActionListener(this); 
 b12.addActionListener(this); 
 b13.addActionListener(this); 
 b14.addActionListener(this); 
 b15.addActionListener(this); 
 b16.addActionListener(this); 
 b17.addActionListener(this); 
 b18.addActionListener(this); 
 b19.addActionListener(this); 
 b20.addActionListener(this); 
 b21.addActionListener(this); 
 b22.addActionListener(this); 
 b23.addActionListener(this); 
 b24.addActionListener(this);
 b25.addActionListener(this); 
 b26.addActionListener(this); 
 b27.addActionListener(this); 
 b28.addActionListener(this);
 
 mi3.addActionListener(this); 
 mi4.addActionListener(this); 
 mi5.addActionListener(this); 
 mi6.addActionListener(this); 
 mi7.addActionListener(this); 
 mi8.addActionListener(this); 
 mi9.addActionListener(this); 
 
 f1.setVisible(true); 
 } 
 
 @Override 
 public void actionPerformed(ActionEvent e) { 

        Object o = e.getSource();

        if (o.equals(b21)) {
            tf.setText(tf.getText() + b21.getLabel());
        } else if (o.equals(b22)) {
            tf.setText(tf.getText() + b22.getLabel());
        } else if (o.equals(b23)) {
            tf.setText(tf.getText() + b23.getLabel());
        } else if (o.equals(b17)) {
            tf.setText(tf.getText() + b17.getLabel());
        } else if (o.equals(b18)) {
            tf.setText(tf.getText() + b18.getLabel());
        } else if (o.equals(b19)) {
            tf.setText(tf.getText() + b19.getLabel());
        } else if (o.equals(b13)) {
            tf.setText(tf.getText() + b13.getLabel());
        } else if (o.equals(b14)) {
            tf.setText(tf.getText() + b14.getLabel());
        } else if (o.equals(b15)) {
            tf.setText(tf.getText() + b15.getLabel());
        } else if (o.equals(b26)) {
            tf.setText(tf.getText() + b26.getLabel());
        } else if (o.equals(b27)) {
            tf.setText(tf.getText() + b27.getLabel());
         
        //C
        } else if (o.equals(b7)) {

            tf.setText("");
        //CE
        } else if (o.equals(b6)) {

            tf.setText("");
            fv = "";
            sv = "";
        //<=
        } else if (o.equals(b8)) {
           fv = tf.getText();
           tf.setText(tf.getText().substring(0, tf.getText().length() - 1));
      
        //+
        } else if (o.equals(b24)) {

            fv = tf.getText();
            op = b24.getLabel();
            tf.setText("");
        //-
        } else if (o.equals(b20)) {

            fv = tf.getText();
            op = b20.getLabel();
            tf.setText("");
        //*
        } else if (o.equals(b16)) {

            fv = tf.getText();
            op = b16.getLabel();
            tf.setText("");
        ///
        } else if (o.equals(b12)) {

            fv = tf.getText();
            op = b12.getLabel();
            tf.setText("");
        //√ alt + 251
        } else if (o.equals(b11)) {

            fv = tf.getText();
            op = b11.getLabel();
        //x² alt + 0178
        } else if (o.equals(b10)) {

            fv = tf.getText();
            op = b10.getLabel();
        //%
        } else if (o.equals(b5)) {

            fv = tf.getText();
            op = b5.getLabel();
        //1/x
        } else if (o.equals(b9)) {

            fv = tf.getText();
            op = b9.getLabel();
        //+/-
        } else if (o.equals(b25)) {

            fv = tf.getText();
            op = b25.getLabel();
        //=
        }else if (o.equals(b28)) {
            sv = tf.getText();

            fdv = Double.parseDouble(fv);
            sdv = Double.parseDouble(sv);
            tf.setText("");

            if (op.equals("+")) {
                tot = fdv + sdv;
                tf.setText(tot + "");
            } else if (op.equals("-")) {
                tot = fdv - sdv;
                tf.setText(tot + "");
            } else if (op.equals("*")) {
                tot = fdv * sdv;
                tf.setText(tot + "");
            } else if (op.equals("/")) {
                if (sdv != 0) {
                    tot = fdv / sdv;
                    tf.setText(tot + "");
                }
            } else if (op.equals("√")) {

                if (fdv > 0) {
                    tot = Math.sqrt(fdv);
                    tf.setText(tot + "");
                } else {
                    tf.setText("Error");
                }
            } else if (op.equals("x²")) {
                tot = fdv * fdv;
                tf.setText(tot + "");

            } else if (op.equals("%")) {

                tot = fdv / 100;
                tf.setText(tot + "");

            } else if (op.equals("1/x")) {
                if (fdv != 0) {
                    tot = 1 / fdv;
                    tf.setText(tot + "");
                }
            } else if (op.equals("+/-")) {
                tot = fdv = -fdv;
                tot = sdv = -sdv;
                tf.setText(tot + "");
                
            //MR
            }else if (o.equals(b1)) {
            fv = String.valueOf(memory);
            op = b1.getLabel();
            tf.setText(sv);
            
            //MnR
            }else if (o.equals(b2)) {
            memory = Double.parseDouble(sv);
            sv = "";
            tf.setText("0");
            
            //M+
            } else if (o.equals(b3)) {
            memory += Double.parseDouble(sv);
            sv = "";
            tf.setText("0");
            
            //M-
            } else if (o.equals(b4)) {
            memory -= Double.parseDouble(sv);
            sv = "";
            tf.setText("0");

        }
            
 }//copy values to clipboard 
 else if(o.equals(mi3)){ 
 String copyText = tf.getText(); 
 StringSelection StSel = new StringSelection(copyText); 
 Clipboard clipboard = 
Toolkit.getDefaultToolkit().getSystemClipboard(); 
 clipboard.setContents(StSel,StSel); 
 
 
 }//newcalwindow 
 else if(o.equals(mi6)){ 
 new calculator(); 
 } 
 //paste values to clipboard 
 
 else if (o.equals(mi7)) { 
 Clipboard clipboard = 
Toolkit.getDefaultToolkit().getSystemClipboard(); 
 Transferable contents = clipboard.getContents(null); 
 
 
 String text = null; 
 try { 
 text = (String) contents.getTransferData(DataFlavor.stringFlavor); 
 } catch (UnsupportedFlavorException ex) { 
 Logger.getLogger(calculator.class.getName()).log(Level.SEVERE, null, 
ex); 
 } catch (IOException ex) { 
 Logger.getLogger(calculator.class.getName()).log(Level.SEVERE, null, 
ex); 
 } 
 
 tf.setText(text); 
 
 } else if(o.equals(mi8)){ 
 Font font4 = new Font("Cambria Math", Font.BOLD, 13); 
 fv=tf.getText(); 
 tf.setText("please contact Rashmi Tharuka on 0740637699."); 
 tf.setFont(font4);
 
 op=mi8.getLabel(); 
 
 } else if(o.equals(mi9)){ 
 Font font4 = new Font("Cambria Math", Font.BOLD, 13); 
 fv=tf.getText(); 
 tf.setText("SAD Assigment 01|JAVA INSTITUTE"); 
 tf.setFont(font4);

 op=mi9.getLabel(); 
 
 } 
 //Dark Theme 
 else if (o.equals(mi5)) { 
 b1.setBackground(c2); 
 b2.setBackground(c2); 
 b3.setBackground(c2); 
 b4.setBackground(c2); 
 b5.setBackground(c2); 
 b6.setBackground(c2); 
 b10.setBackground(c2); 
 b11.setBackground(c2); 
 b15.setBackground(c2); 
 b16.setBackground(c2); 
 b20.setBackground(c2); 
 b21.setBackground(c2); 
 b22.setBackground(c2); 
 b24.setBackground(c2); 
 b25.setBackground(c2); 
 b26.setBackground(c2); 
 b27.setBackground(c2); 
 b28.setBackground(c2);
 
 
 b7.setBackground(c2); 
 b8.setBackground(c2); 
 b9.setBackground(c2); 
 b12.setBackground(c2); 
 b13.setBackground(c2); 
 b14.setBackground(c2); 
 b17.setBackground(c2); 
 b18.setBackground(c2); 
 b19.setBackground(c2); 
 b23.setBackground(c2); 
 p2.setBackground(c2); 
 
 b1.setForeground(c1); 
 b2.setForeground(c1); 
 b3.setForeground(c1); 
 b4.setForeground(c1); 
 b5.setForeground(c1); 
 b6.setForeground(c1); 
 b10.setForeground(c1); 
 b11.setForeground(c1); 
 b15.setForeground(c3); 
 b16.setForeground(c1); 
 b20.setForeground(c1); 
 b21.setForeground(c3); 
 b22.setForeground(c3); 
 b24.setForeground(c1);
 b25.setForeground(c1); 
 b26.setForeground(c3); 
 b27.setForeground(c1); 
 b28.setForeground(c1);

 b7.setForeground(c1); 
 b8.setForeground(c1); 
 b9.setForeground(c1); 
 b12.setForeground(c1); 
 b13.setForeground(c3); 
 b14.setForeground(c3); 
 b17.setForeground(c3); 
 b18.setForeground(c3); 
 b19.setForeground(c3); 
 b23.setForeground(c3); 
 
 tf.setForeground(c3); 
 tf.setBackground(c2); 
 
 } 
 //Light Theme 
 else if (o.equals(mi4)) { 
 b1.setBackground(c6); 
 b2.setBackground(c6); 
 b3.setBackground(c6); 
 b16.setBackground(c6); 
 b17.setBackground(c7); 
 b4.setBackground(c6); 
 b5.setBackground(c6); 
 b6.setBackground(c6); 
 b7.setBackground(c6); 
 b8.setBackground(c6); 
 b9.setBackground(c6); 
 b10.setBackground(c6); 
 b11.setBackground(c6); 
 b12.setBackground(c6); 
 b13.setBackground(c7); 
 b14.setBackground(c7); 
 b15.setBackground(c7); 
 b18.setBackground(c7); 
 b19.setBackground(c7); 
 b20.setBackground(c6); 
 b21.setBackground(c7); 
 b22.setBackground(c7); 
 b23.setBackground(c7); 
 b24.setBackground(c6); 
 b25.setBackground(c6); 
 b26.setBackground(c7); 
 b27.setBackground(c6); 
 b28.setBackground(c6);

 p2.setBackground(c7); 
 
 b1.setForeground(c2); 
 b2.setForeground(c2); 
 b3.setForeground(c2); 
 b4.setForeground(c2); 
 b5.setForeground(c2); 
 b6.setForeground(c2); 
 b10.setForeground(c2); 
 b11.setForeground(c2); 
 b15.setForeground(c2); 
 b16.setForeground(c2); 
 b20.setForeground(c2); 
 b21.setForeground(c2); 
 b22.setForeground(c2); 
 b24.setForeground(c2); 
 b25.setForeground(c2); 
 b26.setForeground(c2); 
 b27.setForeground(c2); 
 b28.setForeground(c2); 
 
 b7.setForeground(c2); 
 b8.setForeground(c2); 
 b9.setForeground(c2); 
 b12.setForeground(c2); 
 b13.setForeground(c2); 
 b14.setForeground(c2); 
 b17.setForeground(c2); 
 b18.setForeground(c2); 
 b19.setForeground(c2); 
 b23.setForeground(c2); 
 
 tf.setForeground(c2); 
 tf.setBackground(c3); 
 
 } 
 }
}
class CreateCal { 
 
 public static void main(String[] args) { 
 
 new calculator(); 
 
 } 
 }
