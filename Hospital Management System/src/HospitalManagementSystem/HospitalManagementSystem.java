package HospitalManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class HospitalManagementSystem {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/hospital";
    private static final String username="root";
    private static final String password="Sanjana@2002";

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            e.printStackTrace();
        }
        Scanner sc=new Scanner(System.in);
        try{
            Connection con= DriverManager.getConnection(url,username,password);
            Patient patient=new Patient(con,sc);
            Doctor doctor=new Doctor(con);
            while (true){
                System.out.println("HOSPITAL MANAGEMENT SYSTEM");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. View Doctors");
                System.out.println("4. Book Appoinment");
                System.out.println("5. Exit");
                System.out.println("Enter your choice :");
                int choice=sc.nextInt();
                switch (choice){
                    case 1:
                        // add paitent
                        patient.addPatient();
                        System.out.println();
                        break;
                    case 2:
                        //view paitent
                        patient.viewPatient();
                        System.out.println();
                        break;
                    case 3:
                        //view doctor
                        doctor.viewDoctor();
                        System.out.println();
                        break;
                    case 4:
                        //book appointment
                        bookAppointment(patient,doctor,con,sc);
                        System.out.println();
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Invaild Choice!!");
                        System.out.println();
                        break;
                }

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static void bookAppointment(Patient patient, Doctor doctor, Connection con,Scanner sc){
        System.out.print("Enter Patient Id:");
        int pid=sc.nextInt();
        System.out.print("Enter Doctor Id:");
        int did=sc.nextInt();
        System.out.print("Enter appoinment date (YYYY-MM-DD) :");
        String appdate=sc.next();
        if(patient.getPatientById(pid) && doctor.getDoctorById(did)){
            if(checkDoctorAvailability(did, appdate,con)){
                String appQuery="INSERT INTO appoinment(patient_id,doctor_id, appoinment_date) VALUES(?, ?, ?)";
                try{
                    PreparedStatement preparedStatement=con.prepareStatement(appQuery);
                    preparedStatement.setInt(1,pid);
                    preparedStatement.setInt(2,did);
                    preparedStatement.setString(3,appdate);
                    int rowaff=preparedStatement.executeUpdate();
                    if(rowaff>0){
                        System.out.println("Appoinment Booked");
                    }else {
                        System.out.println("Failed to Booked the Appoinment!!");
                    }
                }catch (SQLException e){
                    e.printStackTrace();
                }
            }else {
                System.out.println("Sorry!! Doctor is not available on this date");
            }
        }else {
            System.out.println("Check Patient or Doctor Id!!");
        }

    }

    public static boolean checkDoctorAvailability(int doctor_id, String appoinment_date, Connection con){
        String query="SELECT COUNT(*) FROM appoinment WHERE doctor_id = ? AND appoinment_date =?";
        try{
            PreparedStatement preparedStatement=con.prepareStatement(query);
            preparedStatement.setInt(1,doctor_id);
            preparedStatement.setString(2,appoinment_date);
            ResultSet resultSet=preparedStatement.executeQuery();
            if(resultSet.next()) {
                int count = resultSet.getInt(1);
                if (count == 0) {
                    return true;
                } else {
                    return false;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

}

