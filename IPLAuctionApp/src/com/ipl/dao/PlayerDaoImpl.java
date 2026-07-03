package com.ipl.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ipl.pojo.Player;

public class PlayerDaoImpl implements PlayerDao {

    @Override
    public boolean save(Player p) {

        String sql = "insert into player values(?,?,?,?,?)";

        try {

            Connection conn =
                    JdbcFactory.getConnection();

            PreparedStatement st =
                    conn.prepareStatement(sql);

            st.setInt(1, p.getId());
            st.setString(2, p.getName());
            st.setString(3, p.getRole());
            st.setDouble(4, p.getPrice());
            st.setString(5, p.getTeam());

            st.executeUpdate();

            return true;

        } catch(SQLException e) {

            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<Player> getAllPlayers() {

        List<Player> list =
                new ArrayList<>();

        String sql =
                "select * from player";

        try {

            Connection conn =
                    JdbcFactory.getConnection();

            PreparedStatement st =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    st.executeQuery();

            while(rs.next()) {

                Player p =
                        new Player(
                                rs.getInt(1),
                                rs.getString(2),
                                rs.getString(3),
                                rs.getDouble(4),
                                rs.getString(5)
                        );

                list.add(p);
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}