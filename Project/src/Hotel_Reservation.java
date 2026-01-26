import java.sql.*;
import java.util.Scanner;

public class Hotel_Reservation {
    public static void newReservation(int reservationId,String guestName,int roomNo,String contactNo) throws SQLException {
        Connection con=DBConfig.getConnection();
        PreparedStatement ps=con.prepareStatement("INSERT INTO reservation(reservationId,guestName,roomNo,contactNo)values(?,?,?,?)");
        ps.setInt(1,reservationId);
        ps.setString(2,guestName);
        ps.setInt(3,roomNo);
        ps.setString(4,contactNo);
        ps.executeUpdate();
        ps.close();
        con.close();
    }
public static void viewReservation(){
        try{
            Connection con=DBConfig.getConnection();
            Statement statement=con.createStatement();
            ResultSet rs=statement.executeQuery("SELECT * FROM reservation");
            while(rs.next()){
                System.out.println(
                        rs.getInt("reservationId")+" | "+
                                rs.getString("guestName")+" | "+
                                    rs.getInt("roomNo")+" | "+
                                        rs.getString("contactNo")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
}
public static void getRoomNo(int reservationId) throws SQLException {
        Connection con=DBConfig.getConnection();
        PreparedStatement ps=con.prepareStatement("SELECT roomNo from reservation where id=?");
        ps.setInt(1,reservationId);
        ps.executeUpdate();
        ps.close();
        con.close();
        

}
public static void updateReservation(int reservationId,String guestName,int roomNo) throws SQLException {
        Connection con=DBConfig.getConnection();
        String query="UPDATE reservation set guestName=? roomNo=? where reservationId=?";
        PreparedStatement ps=con.prepareStatement(query);
        ps.setString(1,guestName);
        ps.setInt(2,roomNo);
        ps.setInt(3,reservationId);
        ps.executeUpdate();
        ps.close();
        con.close();

}
public static void deleteReservation(int reservationId) throws SQLException {
        Connection con=DBConfig.getConnection();
        String query="delete from reservation where reservationId=? ";
        PreparedStatement ps=con.prepareStatement(query);
        ps.setInt(1,reservationId);
        ps.close();
        con.close();
}

    public static void main(String[] args) throws SQLException {
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("--------------------");
            System.out.println("1.newReservation");
            System.out.println("2.viewReservation");
            System.out.println("3.getRoomNo");
            System.out.println("4.updateReservation");
            System.out.println("5.deleteReservation");
            System.out.println("6.EXIT");
            System.out.println("--------------------");
            System.out.println("Please select your choice ");
            int choice=sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("please enter the reservationId");
                    int reservationId=sc.nextInt();
                    System.out.println("Please enter the Guest name");
                    String name=sc.next();
                    System.out.println("Please enter the room no");
                    int roomNo=sc.nextInt();
                    System.out.println("Please enter the guest phone no");
                    String phone=sc.next();
                    newReservation(reservationId,name,roomNo,phone);
                    break;
                case 2:
                    viewReservation();
                    break;
                case 3:
                    System.out.println("Please enter the reservationId");
                    int id=sc.nextInt();
                    getRoomNo(id);
                    break;
                case 4:
                    System.out.println("Please enter the reservationId ");
                    int ids=sc.nextInt();
                    System.out.println("Please enter the guest name");
                    String nam=sc.next();
                    System.out.println("plaese enter the RoomNo");
                    int no=sc.nextInt();
                    updateReservation(ids,nam,no);
                    break;
                case 5:
                    System.out.println("Please enter the reservationId ");
                    int idss=sc.nextInt();
                    deleteReservation(idss);
                    break;
                case 6:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;


            }
        }
    }
}
