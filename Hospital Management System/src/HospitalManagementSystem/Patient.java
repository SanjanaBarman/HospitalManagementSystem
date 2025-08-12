package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
    private Connection con;
    private Scanner sc;

    public Patient(Connection con, Scanner sc){
        this.con=con;
        this.sc=sc;
    }


    public void addPatient(){
        System.out.print("Enter Patient Name:");
        String pname=sc.next();
        System.out.print("Enter Patient Age:");
        int age=sc.nextInt();
        System.out.print("Enter Patient Gender(M/F/O):");
        char gender=sc.next().charAt(0);

        try{
            String query="INSERT INTO patient(pname, age, gender) VALUES(?, ?, ?)";
            PreparedStatement preparedStatement=con.prepareStatement(query);
            preparedStatement.setString(1, pname);
            preparedStatement.setInt(2,age);
            preparedStatement.setString(3,String.valueOf(gender));
            int affectedRows=preparedStatement.executeUpdate();
            if (affectedRows>0){
                System.out.println("Patient Added Successfully!!");
            }else{
                System.out.println("Failed to add the Patient!!");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void viewPatient(){
        String query="SELECT * FROM patient";
        try{
            PreparedStatement preparedStatement=con.prepareStatement(query);
            ResultSet resultSet=preparedStatement.executeQuery();
            System.out.println("Patients:");
            System.out.println("+--------+-------------------------+---------+--------+");
            System.out.println("| pid    | pname                   |  age     |gender|");
            System.out.println("+--------+-------------------------+---------+--------+");
            while (resultSet.next()){
                int id=resultSet.getInt("pid");
                String name=resultSet.getString("pname");
                int age=resultSet.getInt("age");
                char gender=resultSet.getString("gender").charAt(0);
                System.out.printf("| %-10s | %-20s | %-7s | %-6s |\n",id,name,age,gender);
                System.out.println("+--------+-------------------------+---------+--------+");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public boolean getPatientById(int pid){
        String query="SELECT * FROM patient WHERE pid=?";
        try{
            PreparedStatement preparedStatement=con.prepareStatement(query);
            preparedStatement.setInt(1,pid);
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
