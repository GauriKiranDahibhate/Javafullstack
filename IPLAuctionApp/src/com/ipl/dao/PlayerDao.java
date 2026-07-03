package com.ipl.dao;

import java.util.List;
import com.ipl.pojo.Player;

public interface PlayerDao {

    // save player into database
    boolean save(Player p);

    List<Player> getAllPlayers();

}