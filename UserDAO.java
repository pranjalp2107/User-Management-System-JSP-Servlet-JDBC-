package dao;

import java.sql.*;
import java.util.*;

import model.User;
import util.DBConnection;

public class UserDAO {

    //  SAVE USER
    public static int save(User u){
        int status = 0;

        try{
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, u.getName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPassword());

            status = ps.executeUpdate();

            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }

        return status;
    }

    //  GET ALL USERS
    public static List<User> getAllUsers(){
        List<User> list = new ArrayList<>();

        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users");
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                list.add(u);
            }

            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

    //  DELETE USER
    public static int delete(int id){
        int status = 0;

        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM users WHERE id=?");
            ps.setInt(1, id);

            status = ps.executeUpdate();

            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }

        return status;
    }

    // GET USER BY ID
    public static User getUserById(int id){
        User u = new User();

        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
            }

            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }

        return u;
    }

    //  UPDATE USER
    public static int update(User u){
        int status = 0;

        try{
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE users SET name=?,email=?,password=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, u.getName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPassword());
            ps.setInt(4, u.getId());

            status = ps.executeUpdate();

            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }

        return status;
    }
}