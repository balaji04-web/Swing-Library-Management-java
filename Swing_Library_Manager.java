import javax.swing.*;
import java.sql.*;

public class Swing_Library_Manager extends JFrame 
{
    public static void main(String[] args)
    {
        String url="jdbc:mysql://localhost:3306/Balaji";
    String userName="root";
    String passWord="balaji";
    String query="select*from book";
        JFrame f=new JFrame();
        JTextArea ta=new JTextArea(20,20);
        JScrollPane sp=new JScrollPane(ta);   
    try
    {
    Class.forName("com.mysql.jdbc.Driver");
    Connection con=DriverManager.getConnection(url, userName, passWord);
    Statement st=con.createStatement();
    ResultSet rs=st.executeQuery(query);


    System.out.println("\nAvailable Books:-");
    while(rs.next())
    {
    String text =("S.No : "+rs.getInt(1)+"\nBook : "+
    rs.getString(2)+"\nAuthor : "+rs.getString(3)+
    "\nEdition : "+rs.getString(4)+"\n--------------------\n");
    ta.append(text+"\n");
    }
    rs.close();
    st.close();
    con.close();
}
    catch(Exception e)
    {
        System.out.println(e);
    }
    f.getContentPane().add(sp);
    f.pack();
    f.setVisible(true);
}
}