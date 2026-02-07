import java.sql.*;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    private static final String url="jdbc:mysql://localhost:3306/manage";
    private static final String userName="root";
    private static final String password="gietu";
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        try {
            Connection con = DriverManager.getConnection(url, userName, password);
            System.out.println("Connection done");
            System.out.println("enter the customer id :");
            int cus_id=sc.nextInt();
            String query="{call getBills(?)}";
            CallableStatement cs=con.prepareCall(query);
            cs.setInt(1,cus_id);
            ResultSet rs=cs.executeQuery();
            while(rs.next()){
                int cus_bill=rs.getInt("cus_bill");
                System.out.println("bill is "+cus_bill);

            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

}


