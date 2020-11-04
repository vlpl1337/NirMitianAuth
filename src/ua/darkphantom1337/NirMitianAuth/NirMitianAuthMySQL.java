package ua.darkphantom1337.NirMitianAuth;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;
import com.mysql.jdbc.Statement;

public class NirMitianAuthMySQL {
	
	 public static Connection conn;
	 public static Statement statmt;

    public static void connectToBase(String url, String dbName, String user, String pass) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = (Connection) DriverManager.getConnection(
                    "jdbc:mysql://" + url + "/" + dbName + "?useUnicode=true&characterEncoding=utf8&autoReconnect=true&serverTimezone=UTC", user, pass);
            statmt = (Statement) conn.createStatement();
            statmt.execute(
                    "CREATE TABLE IF NOT EXISTS `nir_mitian_users` (`id` BIGINT PRIMARY KEY,"
                            + "`username` varchar(200),"
                            + "`password` varchar(200))");
            System.out.println("[NirMitianAuth] [" + new SimpleDateFormat("dd/MM/yyyy").format(new Date()) + "] [" + new SimpleDateFormat("HH:mm:ss").format(new Date()) + "] [INFO] -> Successful connect to DataBase!");
        } catch (Exception e) {
            System.out.println("[NirMitianAuth] [" + new SimpleDateFormat("dd/MM/yyyy").format(new Date()) + "] [" + new SimpleDateFormat("HH:mm:ss").format(new Date()) + "] [INFO] -> Error in connect to DataBase!");
            e.printStackTrace();
        }
    }
    
    public static Boolean isRegister(String username) {
        try (PreparedStatement preparedStatement = (PreparedStatement) conn.prepareStatement("SELECT " + "password" + " FROM nir_mitian_users WHERE username = ?;");
        ) {
            preparedStatement.setString(1, username);
            ResultSet e = preparedStatement.executeQuery();
            if (e.next()) {
                String name = e.getString("password");
                e.close();
                return name != null ? true : false;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public static void registerUser(int id, String username, String password) {
        try (PreparedStatement e = (PreparedStatement) conn.prepareStatement(
                "INSERT INTO nir_mitian_users (id,username,password) VALUES (?,?,?) ON DUPLICATE KEY UPDATE password = ?;");
        ) {
            e.setInt(1, id);
            e.setString(2, username);
            e.setString(3, password);
            e.setString(4, password);
            e.executeUpdate();
            e.close();
            e.cancel();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static String getUserPassword(String username) {
        try (PreparedStatement preparedStatement = (PreparedStatement) conn.prepareStatement("SELECT " + "password" + " FROM nir_mitian_users WHERE username = ?;");
        ) {
            preparedStatement.setString(1, username);
            ResultSet e = preparedStatement.executeQuery();
            if (e.next()) {
                String pass = e.getString("password");
                e.close();
                return pass;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
