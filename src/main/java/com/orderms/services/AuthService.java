package com.orderms.services;

import com.orderms.utils.Database;

import java.sql.*;

public class AuthService {

    public static boolean login(
            String user,
            String pass
    ){

        try{

            Connection conn=
                    Database.connect();

            String sql=
                    """
                    SELECT *
                    FROM admins
                    WHERE username=?
                    AND password=?
                    """;

            PreparedStatement stmt=
                    conn.prepareStatement(sql);

            stmt.setString(1,user);

            stmt.setString(2,pass);

            ResultSet rs=
                    stmt.executeQuery();

            return rs.next();

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }

}