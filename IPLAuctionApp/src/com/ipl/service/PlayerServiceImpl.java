package com.ipl.service;

import java.util.List;

import com.ipl.dao.PlayerDaoImpl;
import com.ipl.pojo.Player;

public class PlayerServiceImpl implements PlayerService {

    PlayerDaoImpl dao = new PlayerDaoImpl();

    @Override
    public boolean addPlayer(Player p) {
        return dao.save(p);
    }

    @Override
    public List<Player> getPlayers() {
        return dao.getAllPlayers();
    }

    @Override
    public Player getHighestBidPlayer() {

        return dao.getAllPlayers()
                .stream()
                .max((p1,p2)->Double.compare(
                        p1.getPrice(),
                        p2.getPrice()))
                .orElse(null);
    }

}