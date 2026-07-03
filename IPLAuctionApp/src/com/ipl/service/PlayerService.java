package com.ipl.service;

import java.util.List;
import com.ipl.pojo.Player;

public interface PlayerService {

    boolean addPlayer(Player p);

    List<Player> getPlayers();

    Player getHighestBidPlayer();
}