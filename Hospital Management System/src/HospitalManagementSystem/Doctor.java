package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctor {
    private Connection con;

    public Doctor(Connection con){
        this.con=con;
    }

    public void viewDoctor(){
        String query="SELECT * FROM doctor";
        try{
            PreparedStatement preparedStatement=con.prepareStatement(query);
            ResultSet resultSet=preparedStatement.executeQuery();
            System.out.println("Doctors:");
            System.out.println("+-----+----------------------------+----------------------------------------------------------+");
            System.out.println("| did | dname                      | specialization                                           |");
            System.out.println("+-----+----------------------------+----------------------------------------------------------+");
            while (resultSet.next()){
                int id=resultSet.getInt("did");
                String name=resultSet.getString("dname");
                String sp=resultSet.getString("specialization");
                System.out.printf("| %-3s | %-26s | %-50s |\n",id,name,sp);
                System.out.println("+-----+----------------------------+----------------------------------------------------------+");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public boolean getDoctorById(int did){
        String query="SELECT * FROM doctor WHERE did=?";
        try{
            PreparedStatement preparedStatement=con.prepareStatement(query);
            preparedStatement.setInt(1,did);
            ResultSet resultSet=preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else {
                return false;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
